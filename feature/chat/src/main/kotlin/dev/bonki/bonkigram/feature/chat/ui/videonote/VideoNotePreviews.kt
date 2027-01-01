package dev.bonki.bonkigram.feature.chat.ui.videonote

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.core.ui.theme.sizes
import dev.bonki.bonkigram.feature.chat.ui.composer.ChatBottomBar
import dev.bonki.bonkigram.feature.chat.ui.composer.ComposerText
import dev.bonki.bonkigram.feature.chat.ui.composer.ComposerUiState
import dev.bonki.bonkigram.feature.chat.ui.voice.CameraRationale
import dev.bonki.bonkigram.feature.chat.ui.voice.RecordModeUiState
import dev.bonki.bonkigram.feature.chat.ui.voice.VideoRecordingUiState
import dev.bonki.bonkigram.feature.chat.ui.voice.VoiceRecordingUiState
import dev.bonki.bonkigram.feature.chat.ui.voice.previewMeter

// Round video messages (docs/adr/0032-round-video-messages.md): the composer's camera button, its recording held,
// locked and stopped, the round preview on its placeholder frame, and the rationale before Android asks and once it
// no longer does.

private val VIDEO = RecordModeUiState(video = true, canSwitch = true)

@Composable
private fun VideoComposer(recording: VoiceRecordingUiState?) {
    ChatBottomBar(
        composer = ComposerUiState.Available(canSchedule = true),
        text = remember { ComposerText() },
        onSend = {},
        onFocusChanged = {},
        recording = recording?.copy(meter = previewMeter()),
        recordMode = VIDEO,
    )
}

@BonkiGramPreviews
@Composable
private fun ComposerCameraPreview() {
    BonkiGramPreview { VideoComposer(recording = null) }
}

@BonkiGramPreviews
@Composable
private fun ComposerVideoHeldPreview() {
    BonkiGramPreview { VideoComposer(VoiceRecordingUiState(video = VideoRecordingUiState(canFlip = true))) }
}

@BonkiGramPreviews
@Composable
private fun ComposerVideoLockedPreview() {
    BonkiGramPreview {
        VideoComposer(VoiceRecordingUiState(isLocked = true, video = VideoRecordingUiState(canFlip = true)))
    }
}

@BonkiGramPreviews
@Composable
private fun ComposerVideoStoppedPreview() {
    BonkiGramPreview {
        VideoComposer(
            VoiceRecordingUiState(isLocked = true, isPaused = true, video = VideoRecordingUiState(isStopped = true)),
        )
    }
}

@BonkiGramPreviews
@Composable
private fun RoundVideoFramePreview() {
    BonkiGramPreview {
        RoundVideoFrame(
            recording = VoiceRecordingUiState(meter = previewMeter(), video = VideoRecordingUiState()),
            surfaceRequest = null,
            side = MaterialTheme.sizes.illustrationMaxSize,
        )
    }
}

@BonkiGramPreviews
@Composable
private fun VideoNotePermissionPreview() {
    BonkiGramPreview { VideoNotePermissionContent(CameraRationale(), onNotNow = {}, onContinue = {}) }
}

@BonkiGramPreviews
@Composable
private fun VideoNotePermissionDeniedPreview() {
    BonkiGramPreview {
        VideoNotePermissionContent(CameraRationale(deniedForGood = true), onNotNow = {}, onContinue = {})
    }
}
