package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.ApplicationScope
import dev.bonki.bonkigram.core.common.BonkiGramDispatchers.Default
import dev.bonki.bonkigram.core.common.Dispatcher
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toAuthStep
import dev.bonki.bonkigram.core.data.updates.updateRouter
import dev.bonki.bonkigram.core.domain.model.AuthStep
import dev.bonki.bonkigram.core.domain.model.PasskeyAssertion
import dev.bonki.bonkigram.core.domain.repository.AuthRepository
import dev.bonki.bonkigram.core.domain.repository.SignUpPrivacyOff
import dev.bonki.bonkigram.core.domain.repository.SignUpPrivacyRepository
import dev.bonki.bonkigram.core.tdlib.AuthState
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.withTimeoutOrNull
import org.drinkless.tdlib.TdApi
import javax.inject.Inject
import kotlin.time.ComparableTimeMark
import kotlin.time.TimeSource

/**
 * [AuthRepository] on TDLib's authentication API (`docs/TDLIB.md`). It never logs: phone numbers, codes and passwords
 * pass through only to TDLib. One function per request, as in [AuthRepository] (hence `TooManyFunctions`).
 *
 * Requests wait up to [AUTH_REQUEST_TIMEOUT], longer than TDLib's own limit. TDLib's timeouts in steps become
 * deadlines on [timeSource] from when this singleton first saw the state, so they survive recreated screens.
 */
@Suppress("TooManyFunctions")
@AccountScoped
class TdlibAuthRepository(
    private val client: TdlibClient,
    scope: CoroutineScope,
    dispatcher: CoroutineDispatcher,
    timeSource: TimeSource.WithComparableMarks,
    // Off where the setting is not wired; the app always has one.
    private val signUpPrivacy: SignUpPrivacyRepository = SignUpPrivacyOff,
) : AuthRepository {
    @Inject
    constructor(
        client: TdlibClient,
        @ApplicationScope scope: CoroutineScope,
        @Dispatcher(Default) dispatcher: CoroutineDispatcher,
        // Off where the setting is not wired; the app always has one.
        signUpPrivacy: SignUpPrivacyRepository = SignUpPrivacyOff,
    ) : this(client, scope, dispatcher, ElapsedRealtimeTimeSource, signUpPrivacy)

    private val firstSeen = FirstSeen(timeSource)

    override val authStep: Flow<AuthStep> =
        client
            .updateRouter(scope)
            // Read the current state only once subscribed, so no update in between is missed. The update that set
            // it may still arrive and repeat it; steps are idempotent for collectors.
            .updates(setOf(TdApi.UpdateAuthorizationState::class)) { emit(CurrentAuthState) }
            .mapNotNull { update ->
                when {
                    update === CurrentAuthState -> client.authState.value

                    // From the updates rather than authState, which is conflated and can skip Closed.
                    update is TdApi.UpdateAuthorizationState -> AuthState.from(update.authorizationState)

                    else -> null
                }
            }.map { state -> state.toAuthStep(receivedAt = firstSeen.markOf(state.timeoutPayload())) }
            .flowOn(dispatcher)

    // The client sets authState as TDLib reports a step, before the update goes to the router and its subscribers.
    override fun currentStep(): AuthStep =
        client.authState.value.let { state -> state.toAuthStep(receivedAt = firstSeen.markOf(state.timeoutPayload())) }

    override suspend fun setPhoneNumber(phoneNumber: String): Outcome<Unit> =
        client
            .authRequest(TdApi.SetAuthenticationPhoneNumber(phoneNumber, phoneNumberAuthenticationSettings()))
            .map {}

    override suspend fun resendCode(): Outcome<Unit> =
        client.authRequest(TdApi.ResendAuthenticationCode(TdApi.ResendCodeReasonUserRequest())).map {}

    override suspend fun checkCode(code: String): Outcome<Unit> =
        client.authRequest(TdApi.CheckAuthenticationCode(code)).map {}

    // No other accounts: BonkiGram has one account per installation for now.
    override suspend fun requestQrCode(): Outcome<Unit> =
        client.authRequest(TdApi.RequestQrCodeAuthentication(LongArray(0))).map {}

    // TDLib accepts neither setAuthenticationPhoneNumber nor requestQrCodeAuthentication while it waits for the QR
    // code to be scanned (td/telegram/AuthManager.cpp). logOut on an unauthorized session destroys its keys and
    // closes TDLib; TdlibClient then starts a new instance, which asks for a phone number again.
    override suspend fun cancelQrCode(): Outcome<Unit> = client.authRequest(TdApi.LogOut()).map {}

    override suspend fun passkeySignInRequest(): Outcome<String> =
        client.authRequest(TdApi.GetAuthenticationPasskeyParameters()).map { it.text.orEmpty() }

    override suspend fun checkPasskey(assertion: PasskeyAssertion): Outcome<Unit> =
        client
            .authRequest(
                TdApi.CheckAuthenticationPasskey(
                    assertion.credentialId,
                    assertion.clientData,
                    assertion.authenticatorData,
                    assertion.signature,
                    assertion.userHandle,
                ),
            ).map {}

    override suspend fun checkPassword(password: String): Outcome<Unit> =
        client.authRequest(TdApi.CheckAuthenticationPassword(password)).map {}

    override suspend fun requestPasswordRecovery(): Outcome<Unit> =
        client.authRequest(TdApi.RequestAuthenticationPasswordRecovery()).map {}

    override suspend fun checkPasswordRecoveryCode(code: String): Outcome<Unit> =
        client.authRequest(TdApi.CheckAuthenticationPasswordRecoveryCode(code)).map {}

    override suspend fun recoverPassword(
        code: String,
        newPassword: String,
        newHint: String,
    ): Outcome<Unit> = client.authRequest(TdApi.RecoverAuthenticationPassword(code, newPassword, newHint)).map {}

    /**
     * Finishes registration, asking Telegram not to tell the user's contacts that they joined while "Sign-up privacy"
     * is on (entinyGram FE009): `registerUser`'s `disableNotification`.
     */
    override suspend fun register(
        firstName: String,
        lastName: String,
    ): Outcome<Unit> {
        val quietly = signUpPrivacy.enabled.first()
        return client.authRequest(TdApi.RegisterUser(firstName, lastName, quietly)).map {}
    }

    override suspend fun setEmailAddress(emailAddress: String): Outcome<Unit> =
        client.authRequest(TdApi.SetAuthenticationEmailAddress(emailAddress)).map {}

    override suspend fun checkEmailCode(code: String): Outcome<Unit> =
        client.authRequest(TdApi.CheckAuthenticationEmailCode(TdApi.EmailAddressAuthenticationCode(code))).map {}

    override suspend fun resetEmailAddress(): Outcome<Unit> =
        client.authRequest(TdApi.ResetAuthenticationEmailAddress()).map {}

    override suspend fun logOut(): Outcome<Unit> = client.authRequest(TdApi.LogOut()).map {}
}

/**
 * Login code settings within the Telegram API terms (CLAUDE.md rule 3) and the permissions BonkiGram has: no flash or
 * missed call verification (both read the call log), no SMS Retriever API and no Firebase (official apps only), and
 * no claim that the number belongs to this device. No logout tokens are kept yet.
 */
internal fun phoneNumberAuthenticationSettings() =
    TdApi.PhoneNumberAuthenticationSettings().apply {
        allowFlashCall = false
        allowMissedCall = false
        isCurrentPhoneNumber = false
        hasUnknownPhoneNumber = false
        allowSmsRetrieverApi = false
        firebaseAuthenticationSettings = null
        authenticationTokens = emptyArray()
    }

private suspend fun <T : TdApi.Object> TdlibClient.authRequest(function: TdApi.Function<T>) =
    request(function, AUTH_REQUEST_TIMEOUT)

/**
 * The TdApi object behind a state's timeouts. TDLib builds new objects for every state it reports, so the same
 * object means the same report, whether it came as an update or as the current state.
 */
private fun AuthState.timeoutPayload(): Any? =
    when (this) {
        is AuthState.WaitCode -> codeInfo
        is AuthState.WaitEmailCode -> codeInfo
        else -> null
    }

/** When a state report was first seen; a new report (another [markOf] key) starts a new mark. */
private class FirstSeen(
    private val timeSource: TimeSource.WithComparableMarks,
) {
    private var key: Any? = null
    private var mark: ComparableTimeMark? = null

    @Synchronized
    fun markOf(key: Any?): ComparableTimeMark {
        val known = mark?.takeIf { key != null && key === this.key }
        return known ?: timeSource.markNow().also {
            this.key = key
            mark = it
        }
    }
}

/** Marks the point of subscription in [TdlibAuthRepository.authStep]; never sent by TDLib. */
private object CurrentAuthState : TdApi.Update() {
    override fun getConstructor() = 0
}
