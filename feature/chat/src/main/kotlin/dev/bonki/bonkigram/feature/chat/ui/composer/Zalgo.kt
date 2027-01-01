package dev.bonki.bonkigram.feature.chat.ui.composer

/** Combining marks a character keeps; more than this is glitch text (entinyGram FE114). */
private const val MAX_MARKS = 1

/**
 * Zalgo filter (entinyGram FE114): strips stacked combining marks, so a character carries at most [MAX_MARKS] of them
 * and glitch text reads normally again. Plain text is returned unchanged.
 */
internal fun stripZalgo(text: String): String {
    if (text.isEmpty()) return text
    val out = StringBuilder(text.length)
    var marks = 0
    for (ch in text) {
        if (isCombining(ch)) {
            if (marks < MAX_MARKS) {
                out.append(ch)
                marks++
            }
        } else {
            out.append(ch)
            marks = 0
        }
    }
    return out.toString()
}

/** Whether [ch] is a combining mark: non-spacing, spacing or enclosing. */
private fun isCombining(ch: Char): Boolean =
    when (Character.getType(ch).toByte()) {
        Character.NON_SPACING_MARK, Character.COMBINING_SPACING_MARK, Character.ENCLOSING_MARK -> true
        else -> false
    }
