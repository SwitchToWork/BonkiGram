package dev.bonki.bonkigram.feature.media.profilephoto

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.bonki.bonkigram.core.ui.trace.MediaViewerTrace
import dev.bonki.bonkigram.core.ui.transition.MEDIA_FLIGHT_ENABLED
import dev.bonki.bonkigram.feature.media.ui.ControlsHintEffect
import dev.bonki.bonkigram.feature.media.ui.ControlsHintViewModel
import dev.bonki.bonkigram.feature.media.ui.LocalCachedImages
import dev.bonki.bonkigram.feature.media.ui.LocalFileProgress
import dev.bonki.bonkigram.feature.media.ui.LocalLowRamDevice
import dev.bonki.bonkigram.feature.media.ui.MEDIA_VIEWER_TEST_TAG
import dev.bonki.bonkigram.feature.media.ui.MediaViewerEffects
import dev.bonki.bonkigram.feature.media.ui.MediaViewerEvent
import dev.bonki.bonkigram.feature.media.ui.MediaViewerScreen
import dev.bonki.bonkigram.feature.media.ui.ViewerExits
import dev.bonki.bonkigram.feature.media.ui.rememberCachedImages
import dev.bonki.bonkigram.feature.media.ui.rememberLowRamDevice
import dev.bonki.bonkigram.feature.media.ui.rememberMediaDragOut

/**
 * The media viewer ([MediaViewerScreen]) on a user's profile photos ([ProfilePhotoViewerViewModel]), above their
 * profile: its zoom, gestures, keyboard, controls, Share and Save, without what is about messages and videos. [onBack]
 * leaves it.
 */
@Composable
internal fun ProfilePhotoViewer(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ProfilePhotoViewerViewModel = hiltViewModel(),
    hint: ControlsHintViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    // The viewer is gone once its exit transition settled (docs/PERFORMANCE.md §9, "Opening and closing media").
    DisposableEffect(Unit) { onDispose { MediaViewerTrace.endClose() } }
    val snackbarHostState = remember { SnackbarHostState() }
    MediaViewerEffects(
        effects = viewModel.effects,
        snackbarHostState = snackbarHostState,
        onEvent = viewModel::onEvent,
        exits = remember(onBack) { ViewerExits(onBack) },
    )
    ControlsHintEffect(hint, snackbarHostState)
    // Hiding the controls goes to the hint's view model; everything else to the photos'.
    val onEvent =
        remember(viewModel, hint) {
            { event: MediaViewerEvent ->
                if (event == MediaViewerEvent.ControlsHidden) hint.onControlsHidden() else viewModel.onEvent(event)
            }
        }
    val progress = viewModel.downloadProgress.collectAsStateWithLifecycle()
    // Read where each indicator draws: a download's progress composes nothing else (LocalFileProgress).
    val fileProgress = remember(progress) { { fileId: Int -> progress.value[fileId] } }
    CompositionLocalProvider(
        LocalFileProgress provides fileProgress,
        // What the profile decoded: the photo shows from the first frame.
        LocalCachedImages provides rememberCachedImages(),
        LocalLowRamDevice provides (MEDIA_FLIGHT_ENABLED && rememberLowRamDevice()),
    ) {
        MediaViewerScreen(
            state = state,
            onEvent = onEvent,
            onBack = onBack,
            modifier = modifier.testTag(MEDIA_VIEWER_TEST_TAG),
            snackbarHostState = snackbarHostState,
            dragOut = rememberMediaDragOut(),
        )
    }
}
