package dev.bonki.bonkigram.core.ui.sticker

/**
 * The last reason a sticker could not be drawn, for the Bonki features page to show beside the device's video sticker
 * decoder: a file that never plays says why. Written by [StickerFailures] whenever a sticker's file is left undrawn.
 */
object StickerProblems {
    @Volatile
    private var lastProblem: String? = null

    /** The last problem told, or null where no sticker failed since the app started. */
    val last: String? get() = lastProblem

    /** Records [problem] as the last one. */
    internal fun record(problem: String) {
        lastProblem = problem
    }
}
