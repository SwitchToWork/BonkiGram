package dev.bonki.bonkigram.feature.chat.ui.composer

import dev.bonki.bonkigram.core.domain.model.FormattedText
import kotlin.math.abs

/**
 * Calculator in messages (entinyGram FE184): a message typed as `=2+2*3` is sent as `2+2*3 = 8`, counted on the device.
 * Anything that is not a sum, or a text with formatting, is sent as typed.
 */
internal fun withCalculator(content: FormattedText): FormattedText {
    val typed = content.text
    if (!typed.startsWith("=") || content.entities.isNotEmpty()) return content
    val expression = typed.substring(1).trim()
    if (expression.isEmpty()) return content
    val value = Calculator.evaluate(expression) ?: return content
    return content.copy(text = "$expression = ${Calculator.format(value)}")
}

/** A small arithmetic evaluator: + - * / ^ , parentheses, unary minus, decimals. Null when it does not parse. */
internal object Calculator {
    fun evaluate(expression: String): Double? =
        try {
            Parser(expression).parse()
        } catch (_: IllegalArgumentException) {
            null
        }

    /** Whole numbers without a decimal point; anything else as Kotlin prints it. */
    fun format(value: Double): String =
        if (abs(value) < 1e15 && value == value.toLong().toDouble()) value.toLong().toString() else value.toString()

    private class Parser(
        private val s: String,
    ) {
        private var i = 0

        fun parse(): Double {
            val value = expr()
            skip()
            require(i == s.length) { "trailing input" }
            return value
        }

        private fun expr(): Double {
            var value = term()
            while (true) {
                skip()
                when (peek()) {
                    '+' -> {
                        i++
                        value += term()
                    }

                    '-' -> {
                        i++
                        value -= term()
                    }

                    else -> return value
                }
            }
        }

        private fun term(): Double {
            var value = power()
            while (true) {
                skip()
                when (peek()) {
                    '*', '×' -> {
                        i++
                        value *= power()
                    }

                    '/', '÷' -> {
                        i++
                        value /= power()
                    }

                    else -> return value
                }
            }
        }

        private fun power(): Double {
            val base = unary()
            skip()
            if (peek() == '^') {
                i++
                return Math.pow(base, power())
            }
            return base
        }

        private fun unary(): Double {
            skip()
            return when (peek()) {
                '-' -> {
                    i++
                    -unary()
                }

                '+' -> {
                    i++
                    unary()
                }

                else -> primary()
            }
        }

        private fun primary(): Double {
            skip()
            val c = peek() ?: throw IllegalArgumentException("unexpected end")
            if (c == '(') {
                i++
                val value = expr()
                skip()
                require(peek() == ')') { "missing )" }
                i++
                return value
            }
            val start = i
            while (i < s.length && (s[i].isDigit() || s[i] == '.' || s[i] == ',')) i++
            require(i > start) { "number expected" }
            val number = s.substring(start, i).replace(',', '.')
            return number.toDoubleOrNull() ?: throw IllegalArgumentException("bad number")
        }

        private fun peek(): Char? = if (i < s.length) s[i] else null

        private fun skip() {
            while (i < s.length && s[i].isWhitespace()) i++
        }
    }
}
