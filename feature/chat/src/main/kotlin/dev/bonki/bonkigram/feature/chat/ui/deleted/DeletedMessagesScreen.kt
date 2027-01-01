package dev.bonki.bonkigram.feature.chat.ui.deleted

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.bonki.bonkigram.core.domain.model.Message
import dev.bonki.bonkigram.core.ui.theme.spacing
import dev.bonki.bonkigram.feature.chat.R
import dev.bonki.bonkigram.feature.chat.ui.composer.textOrCaption
import java.text.DateFormat
import java.util.Date
import dev.bonki.bonkigram.core.ui.R as UiR

/** The deleted archive of the chat this page was opened for ([DeletedMessagesViewModel]). */
@Composable
internal fun DeletedMessagesRoute(
    onBack: () -> Unit,
    viewModel: DeletedMessagesViewModel = hiltViewModel(),
) {
    val deleted by viewModel.deleted.collectAsStateWithLifecycle()
    DeletedMessagesScreen(deleted = deleted, onBack = onBack, onForget = viewModel::forget)
}

/**
 * The messages chat kept as deleted (entinyGram FE002, "Keep deleted messages"), newest first: each with its text and
 * the time it was sent, a button to forget it for good; a note while none is kept.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DeletedMessagesScreen(
    deleted: List<Message>,
    onBack: () -> Unit,
    onForget: (Long) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.chat_deleted_archive)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(UiR.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.chat_back),
                        )
                    }
                },
            )
        },
    ) { padding ->
        if (deleted.isEmpty()) {
            Text(
                text = stringResource(R.string.chat_deleted_archive_empty),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(padding).padding(MaterialTheme.spacing.large),
            )
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
                items(deleted, key = { it.id }) { message ->
                    DeletedMessageRow(message, onForget = { onForget(message.id) })
                }
            }
        }
    }
}

/** One kept deleted message: its text, when it was sent, and a button to forget it for good. */
@Composable
private fun DeletedMessageRow(
    message: Message,
    onForget: () -> Unit,
) {
    val time =
        remember(message.date) {
            DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(Date(message.date * MILLIS))
        }
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = MaterialTheme.spacing.large, vertical = MaterialTheme.spacing.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = message.textOrCaption.text.ifEmpty { stringResource(R.string.chat_deleted_archive_media) },
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(text = time, style = MaterialTheme.typography.labelSmall)
        }
        IconButton(onClick = onForget) {
            Icon(
                painter = painterResource(UiR.drawable.ic_delete),
                contentDescription = stringResource(R.string.chat_deleted_archive_forget),
            )
        }
    }
}

private const val MILLIS = 1000L
