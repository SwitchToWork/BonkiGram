package dev.bonki.bonkigram.core.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.bonki.bonkigram.core.data.export.AndroidDocumentTree
import dev.bonki.bonkigram.core.data.export.AndroidExportFolderRepository
import dev.bonki.bonkigram.core.data.export.DocumentChatExporter
import dev.bonki.bonkigram.core.data.export.DocumentTree
import dev.bonki.bonkigram.core.data.repository.TdlibChatExportRepository
import dev.bonki.bonkigram.core.domain.repository.ChatExportRepository
import dev.bonki.bonkigram.core.domain.repository.ChatExporter
import dev.bonki.bonkigram.core.domain.repository.ExportFolderRepository

/**
 * Chat export (`docs/adr/0021-chat-export.md`): the folders of the Storage Access Framework, which are the device's.
 * TDLib's side and the exporter are the account's ([RepositoryModule]). None keeps state between exports.
 */
@Module
@InstallIn(SingletonComponent::class)
interface ChatExportModule {
    @Binds
    fun exportFolderRepository(repository: AndroidExportFolderRepository): ExportFolderRepository

    @Binds
    fun documentTree(tree: AndroidDocumentTree): DocumentTree
}
