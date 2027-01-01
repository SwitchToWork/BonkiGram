package dev.bonki.bonkigram.feature.media.storyalbum

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.theme.spacing
import dev.bonki.bonkigram.feature.media.R

@Preview(name = "Albums on a profile")
@Composable
private fun StoryAlbumsPreview() =
    BonkiGramPreview {
        Surface {
            StoryAlbumsContent(StoryAlbumPreviewData.albums, {}, Modifier.padding(MaterialTheme.spacing.medium))
        }
    }

@Preview(name = "Album")
@Composable
private fun StoryAlbumPreview() = AlbumPreview(StoryAlbumPreviewData.album)

@Preview(name = "Album, the user's own")
@Composable
private fun StoryAlbumOwnPreview() = AlbumPreview(StoryAlbumPreviewData.album.copy(canEdit = true))

@Preview(name = "Album, renaming")
@Composable
private fun AlbumNameDialogPreview() =
    BonkiGramPreview {
        AlbumNameContent(R.string.story_album_rename_title, R.string.story_album_save, {}, {}, initial = "Hampi trip")
    }

@Preview(name = "Album, loading more")
@Composable
private fun StoryAlbumLoadingMorePreview() = AlbumPreview(StoryAlbumPreviewData.loadingMore)

@Preview(name = "Album, next page failed")
@Composable
private fun StoryAlbumMoreFailedPreview() = AlbumPreview(StoryAlbumPreviewData.moreFailed)

@Preview(name = "Album, empty")
@Composable
private fun StoryAlbumEmptyPreview() = AlbumPreview(StoryAlbumPreviewData.empty)

@Preview(name = "Album, loading")
@Composable
private fun StoryAlbumLoadingPreview() = AlbumPreview(StoryAlbumUiState.Loading)

@Preview(name = "Album, error")
@Composable
private fun StoryAlbumErrorPreview() = AlbumPreview(StoryAlbumPreviewData.error)

@Composable
private fun AlbumPreview(state: StoryAlbumUiState) =
    BonkiGramPreview { StoryAlbumScreen(state, onEvent = {}, onBack = {}, onOpenStory = {}) }
