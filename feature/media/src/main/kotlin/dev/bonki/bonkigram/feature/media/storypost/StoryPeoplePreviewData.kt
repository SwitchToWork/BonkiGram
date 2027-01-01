package dev.bonki.bonkigram.feature.media.storypost

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import kotlinx.collections.immutable.persistentListOf

/** The states of "Selected people", for previews and goldens. */
internal object StoryPeoplePreviewData {
    val loading = StoryPeopleUiState.Loading

    val contacts =
        StoryPeopleUiState.Content(
            candidates =
                persistentListOf(
                    StoryPerson(7, "Grace Hopper", null, isPicked = true),
                    StoryPerson(8, "Alan Turing", null, isPicked = false),
                    StoryPerson(9, "Katherine Johnson", null, isPicked = true),
                    StoryPerson(10, "Edsger Dijkstra", null, isPicked = false),
                ),
            pickedCount = 2,
        )

    val noMatches = StoryPeopleUiState.Content(persistentListOf(), pickedCount = 0, noMatches = true)

    val noContacts = StoryPeopleUiState.Content(persistentListOf(), pickedCount = 0)

    val error = StoryPeopleUiState.Error(DomainError.Network)
}

@Composable
private fun Preview(
    state: StoryPeopleUiState,
    query: String = "",
) {
    BonkiGramPreview {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            StoryPeopleContent(state, query) {}
        }
    }
}

@BonkiGramPreviews
@Composable
private fun StoryPeopleContactsPreview() = Preview(StoryPeoplePreviewData.contacts)

@BonkiGramPreviews
@Composable
private fun StoryPeopleLoadingPreview() = Preview(StoryPeoplePreviewData.loading)

@BonkiGramPreviews
@Composable
private fun StoryPeopleNoMatchesPreview() = Preview(StoryPeoplePreviewData.noMatches, query = "zz")

@BonkiGramPreviews
@Composable
private fun StoryPeopleNoContactsPreview() = Preview(StoryPeoplePreviewData.noContacts)

@BonkiGramPreviews
@Composable
private fun StoryPeopleErrorPreview() = Preview(StoryPeoplePreviewData.error)
