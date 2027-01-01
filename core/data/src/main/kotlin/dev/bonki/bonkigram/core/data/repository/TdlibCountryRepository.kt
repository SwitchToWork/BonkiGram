package dev.bonki.bonkigram.core.data.repository

import dev.bonki.bonkigram.core.common.result.Outcome
import dev.bonki.bonkigram.core.common.result.map
import dev.bonki.bonkigram.core.data.di.AccountScoped
import dev.bonki.bonkigram.core.data.mapper.toCountry
import dev.bonki.bonkigram.core.data.mapper.toPhoneNumberInfo
import dev.bonki.bonkigram.core.domain.model.Country
import dev.bonki.bonkigram.core.domain.model.PhoneNumberInfo
import dev.bonki.bonkigram.core.domain.repository.CountryRepository
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import org.drinkless.tdlib.TdApi
import javax.inject.Inject

/** [CountryRepository] on TDLib's country list, which works before login too. */
@AccountScoped
class TdlibCountryRepository
    @Inject
    constructor(
        private val client: TdlibClient,
    ) : CountryRepository {
        override suspend fun countries(): Outcome<List<Country>> =
            client.request(TdApi.GetCountries()).map { result -> result.countries.orEmpty().map { it.toCountry() } }

        override suspend fun currentCountryCode(): Outcome<String> =
            client.request(TdApi.GetCountryCode()).map { it.text.orEmpty() }

        override suspend fun phoneNumberInfo(phoneNumberPrefix: String): Outcome<PhoneNumberInfo> =
            client.request(TdApi.GetPhoneNumberInfo(phoneNumberPrefix)).map { it.toPhoneNumberInfo() }
    }
