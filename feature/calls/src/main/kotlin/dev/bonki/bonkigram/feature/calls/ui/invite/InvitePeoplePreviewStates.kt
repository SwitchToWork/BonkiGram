package dev.bonki.bonkigram.feature.calls.ui.invite

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import kotlinx.collections.immutable.persistentListOf

/** The states of "Add people", for previews and goldens. */
internal object InvitePeoplePreviewStates {
    val loading = InvitePeopleUiState.Loading

    val contacts =
        InvitePeopleUiState.Content(
            candidates =
                persistentListOf(
                    InviteCandidate(7, "Grace Hopper", null, isPicked = true),
                    InviteCandidate(8, "Alan Turing", null, isPicked = false),
                    InviteCandidate(9, "Katherine Johnson", null, isPicked = true),
                    InviteCandidate(10, "Edsger Dijkstra", null, isPicked = false),
                ),
            pickedCount = 2,
        )

    val noMatches = InvitePeopleUiState.Content(persistentListOf(), pickedCount = 0, noMatches = true)

    val noContacts = InvitePeopleUiState.Content(persistentListOf(), pickedCount = 0)

    val error = InvitePeopleUiState.Error(DomainError.Network)
}

@Composable
private fun Preview(
    state: InvitePeopleUiState,
    query: String = "",
) {
    BonkiGramPreview {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            InvitePeopleContent(state, query) {}
        }
    }
}

@BonkiGramPreviews
@Composable
private fun InvitePeopleContactsPreview() = Preview(InvitePeoplePreviewStates.contacts)

@BonkiGramPreviews
@Composable
private fun InvitePeopleLoadingPreview() = Preview(InvitePeoplePreviewStates.loading)

@BonkiGramPreviews
@Composable
private fun InvitePeopleNoMatchesPreview() = Preview(InvitePeoplePreviewStates.noMatches, query = "zz")

@BonkiGramPreviews
@Composable
private fun InvitePeopleNoContactsPreview() = Preview(InvitePeoplePreviewStates.noContacts)

@BonkiGramPreviews
@Composable
private fun InvitePeopleErrorPreview() = Preview(InvitePeoplePreviewStates.error)
