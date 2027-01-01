package dev.bonki.bonkigram.feature.chat.ui.sendas

import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import dev.bonki.bonkigram.core.ui.component.Avatar
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.text.UiText
import dev.bonki.bonkigram.core.ui.text.resolve
import dev.bonki.bonkigram.core.ui.theme.sizes
import dev.bonki.bonkigram.feature.chat.R

/**
 * The send-as button at the start of the composer, before the attach button (`REQUIREMENTS.md` FR-C5,
 * `docs/DESIGN_SYSTEM.md` §6 "Composer"): the avatar of who new messages go out as ([choice]), small
 * (`sizes.avatarExtraSmall`) in a small icon button (the default `IconButtonDefaults.smallContainerSize`) whose state
 * layer morphs in the Expressive shapes while pressed, with a 48 dp touch target, centred on a one-line text field. It
 * opens the send-as picker ([onClick]). Screen readers hear who the user sends as ("Send as …"), as a button.
 */
@Composable
internal fun SendAsButton(
    choice: SendAsChoice,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val name = choice.name.resolve()
    val description = stringResource(R.string.send_as_button, name)
    IconButton(
        onClick = onClick,
        modifier = modifier.semantics { contentDescription = description },
        shapes = IconButtonDefaults.shapes(),
    ) {
        Avatar(
            photo = choice.photo,
            name = name,
            id = choice.id,
            size = MaterialTheme.sizes.avatarExtraSmall,
        )
    }
}

@BonkiGramPreviews
@Composable
private fun SendAsButtonPreview() {
    BonkiGramPreview {
        SendAsButton(SendAsChoice(id = -200, name = UiText.Plain("BonkiGram News"), photo = null), onClick = {})
    }
}
