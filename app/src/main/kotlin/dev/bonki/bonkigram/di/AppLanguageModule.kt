package dev.bonki.bonkigram.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.domain.repository.AppLanguageRepository
import dev.bonki.bonkigram.language.PlatformAppLanguageRepository

/**
 * The [AppLanguageRepository] binding. In `:app`, which lists the languages it ships (the generated
 * `res/xml/locales_config.xml`) and applies the language to its activity before Android 13, so the Language page of
 * `:feature:settings` reads it without depending on `:app`.
 */
@Module
@InstallIn(SingletonComponent::class)
interface AppLanguageModule {
    @Binds
    fun appLanguageRepository(repository: PlatformAppLanguageRepository): AppLanguageRepository
}
