package dev.bonki.bonkigram.feature.media.storyalbum

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.github.takahirom.roborazzi.captureRoboImage
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.domain.model.Contrast
import dev.bonki.bonkigram.core.domain.model.ThemeMode
import dev.bonki.bonkigram.core.ui.illustration.LocalIllustrationStill
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.media.ui.COMPACT
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Goldens of a profile's Stories tab (`docs/TESTING.md`, owner decision 2026-11-20): the album covers with their
 * counts over the stories in light, dark, high contrast, right to left and at 200% font scale; then "No stories yet"
 * and a failure (loading is left out: its indicator morphs). Brand colors; pictures show their placeholders.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = COMPACT)
class ProfileStoriesScreenshotTest {
    @Test
    fun storiesLight() = capture(StoryAlbumPreviewData.profileStories)

    @Test
    fun storiesOwnLight() = capture(StoryAlbumPreviewData.profileStories.copy(canCreateAlbum = true))

    @Test
    fun storiesDark() = capture(StoryAlbumPreviewData.profileStories, ThemeMode.Dark)

    @Test
    fun storiesHighContrast() = capture(StoryAlbumPreviewData.profileStories, contrast = Contrast.High)

    @Test
    fun storiesRtl() = capture(StoryAlbumPreviewData.profileStories, layoutDirection = LayoutDirection.Rtl)

    @Test
    @Config(fontScale = 2f)
    fun storiesFontScale200() = capture(StoryAlbumPreviewData.profileStories)

    @Test
    fun emptyLight() = capture(ProfileStoriesUiState.Empty)

    @Test
    fun errorLight() = capture(ProfileStoriesUiState.Error(DomainError.Network))

    private fun capture(
        state: ProfileStoriesUiState,
        themeMode: ThemeMode = ThemeMode.Light,
        contrast: Contrast = Contrast.Standard,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
    ) = captureRoboImage {
        CompositionLocalProvider(LocalLayoutDirection provides layoutDirection, LocalIllustrationStill provides true) {
            BonkiGramTheme(
                themeMode = themeMode,
                dynamicColor = false,
                contrast = contrast,
            ) { ProfileStoriesGrid(state) }
        }
    }
}
