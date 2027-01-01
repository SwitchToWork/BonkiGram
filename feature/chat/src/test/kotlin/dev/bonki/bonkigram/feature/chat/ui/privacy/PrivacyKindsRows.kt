package dev.bonki.bonkigram.feature.chat.ui.privacy

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import dev.bonki.bonkigram.core.domain.model.FileState
import dev.bonki.bonkigram.core.ui.theme.spacing
import dev.bonki.bonkigram.feature.chat.ui.ChatEvent
import dev.bonki.bonkigram.feature.chat.ui.ChatItem
import dev.bonki.bonkigram.feature.chat.ui.MessageBubbleRow
import dev.bonki.bonkigram.feature.chat.ui.MessageJumpState
import dev.bonki.bonkigram.feature.chat.ui.MessageLiftState
import dev.bonki.bonkigram.feature.chat.ui.MessageShortcuts
import dev.bonki.bonkigram.feature.chat.ui.RowSelection
import dev.bonki.bonkigram.feature.chat.ui.attach.MessageUpload
import dev.bonki.bonkigram.feature.chat.ui.content.Playback
import dev.bonki.bonkigram.feature.chat.ui.drop.MessageDragOut
import dev.bonki.bonkigram.feature.chat.ui.rememberBubbleResources
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentMapOf

internal const val PRIVACY_ROW_TAG = "privacyRow"

/** The list's rows of [bubbles], one under another, on the conversation's surface. */
@Composable
internal fun PrivacyKindsRows(
    bubbles: List<ChatItem.Bubble>,
    onEvent: (ChatEvent) -> Unit = {},
    playback: Playback = Playback.Stopped,
    fileState: FileState? = null,
    lift: MessageLiftState = remember { MessageLiftState() },
    uploads: ImmutableMap<Long, MessageUpload> = persistentMapOf(),
    dragOut: MessageDragOut? = null,
    selection: RowSelection? = null,
) {
    val jump = remember { MessageJumpState() }
    val resources = rememberBubbleResources(jump, MessageShortcuts(), lift = lift, dragOut = dragOut)
    Surface(color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.fillMaxWidth().padding(MaterialTheme.spacing.medium)) {
            bubbles.forEach { bubble ->
                MessageBubbleRow(
                    bubble,
                    fileState,
                    playback,
                    resources,
                    onEvent,
                    modifier = Modifier.testTag(PRIVACY_ROW_TAG),
                    uploads = uploads,
                    selection = selection,
                )
            }
        }
    }
}
