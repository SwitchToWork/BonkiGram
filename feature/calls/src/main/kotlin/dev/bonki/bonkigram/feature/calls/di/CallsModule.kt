package dev.bonki.bonkigram.feature.calls.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.feature.calls.CallClock
import dev.bonki.bonkigram.feature.calls.CallForeground
import dev.bonki.bonkigram.feature.calls.CallTones
import dev.bonki.bonkigram.feature.calls.CallerNames
import dev.bonki.bonkigram.feature.calls.ChatTitles
import dev.bonki.bonkigram.feature.calls.engine.CallEngine
import dev.bonki.bonkigram.feature.calls.engine.DemoAwareCallEngine
import dev.bonki.bonkigram.feature.calls.engine.DemoAwareScreenCaptureConsent
import dev.bonki.bonkigram.feature.calls.engine.ScreenCaptureConsent
import dev.bonki.bonkigram.feature.calls.service.CallService
import dev.bonki.bonkigram.feature.calls.service.RepositoryChatTitles
import dev.bonki.bonkigram.feature.calls.service.RepositoryGroupCallChats
import dev.bonki.bonkigram.feature.calls.service.SystemCallClock
import dev.bonki.bonkigram.feature.calls.service.ToneGeneratorCallTones
import dev.bonki.bonkigram.feature.calls.service.UserCallerNames
import dev.bonki.bonkigram.feature.calls.system.CallSystem
import dev.bonki.bonkigram.feature.calls.system.TelecomCallSystem
import dev.bonki.bonkigram.feature.calls.ui.AndroidCameraAccess
import dev.bonki.bonkigram.feature.calls.ui.AndroidMicrophoneAccess
import dev.bonki.bonkigram.feature.calls.ui.CameraAccess
import dev.bonki.bonkigram.feature.calls.ui.GroupCallChats
import dev.bonki.bonkigram.feature.calls.ui.MicrophoneAccess

/** The call managers' parts on the device: the engine, Telecom, the service, the tones, the clock and the names. */
@Module
@InstallIn(SingletonComponent::class)
internal interface CallsModule {
    // NTgCalls, or the demo's engine while the demo shows (docs/adr/0034-demo-mode-for-store-review.md).
    @Binds
    fun callEngine(engine: DemoAwareCallEngine): CallEngine

    @Binds
    fun screenCaptureConsent(consent: DemoAwareScreenCaptureConsent): ScreenCaptureConsent

    @Binds
    fun callSystem(system: TelecomCallSystem): CallSystem

    @Binds
    fun callForeground(starter: CallService.Starter): CallForeground

    @Binds
    fun callTones(tones: ToneGeneratorCallTones): CallTones

    @Binds
    fun callerNames(names: UserCallerNames): CallerNames

    @Binds
    fun chatTitles(titles: RepositoryChatTitles): ChatTitles

    @Binds
    fun groupCallChats(chats: RepositoryGroupCallChats): GroupCallChats

    @Binds
    fun microphoneAccess(access: AndroidMicrophoneAccess): MicrophoneAccess

    @Binds
    fun cameraAccess(access: AndroidCameraAccess): CameraAccess

    companion object {
        @Provides
        fun callClock(): CallClock = SystemCallClock
    }
}
