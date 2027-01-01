package dev.bonki.bonkigram.feature.settings.ui.passkeys

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun PasskeysScreenPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.content,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenRemovingPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.removing,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenAddingPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.adding,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenDialogPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.dialog,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenEmptyPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.empty,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenOldAndroidPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.content,
            canAdd = false,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenLoadingPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.loading,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun PasskeysScreenErrorPreview() {
    BonkiGramPreview {
        PasskeysScreen(
            state = PasskeysPreviewStates.error,
            canAdd = true,
            onEvent = {},
            onOpen = {},
            onBack = {},
        )
    }
}
