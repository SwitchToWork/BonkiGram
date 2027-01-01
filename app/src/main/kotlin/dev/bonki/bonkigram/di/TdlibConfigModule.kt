package dev.bonki.bonkigram.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.BuildConfig
import dev.bonki.bonkigram.core.tdlib.TdlibConfig

/** TDLib settings from `BuildConfig`; the API credentials come from the git-ignored `secrets.properties`. */
@Module
@InstallIn(SingletonComponent::class)
object TdlibConfigModule {
    @Provides
    fun tdlibConfig(): TdlibConfig =
        TdlibConfig(
            apiId = BuildConfig.TELEGRAM_API_ID,
            apiHash = BuildConfig.TELEGRAM_API_HASH,
            appVersionName = BuildConfig.VERSION_NAME,
            isDebug = BuildConfig.DEBUG,
        )
}
