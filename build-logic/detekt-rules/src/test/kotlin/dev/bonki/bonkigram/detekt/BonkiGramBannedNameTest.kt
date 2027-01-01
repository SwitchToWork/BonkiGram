package dev.bonki.bonkigram.detekt

import io.gitlab.arturbosch.detekt.api.Finding
import io.gitlab.arturbosch.detekt.test.assertThat
import io.gitlab.arturbosch.detekt.test.lint
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.params.provider.ValueSource
import java.nio.file.Path
import kotlin.io.path.createParentDirectories
import kotlin.io.path.writeText

/** [BonkiGramGlobalScope], [BonkiGramRunBlocking], [BonkiGramComposedModifier] and [BonkiGramSubcomposeAsyncImage]. */
class BonkiGramBannedNameTest {
    @TempDir
    lateinit var projectDir: Path

    private fun lint(
        rule: BonkiGramBannedName,
        code: String,
        path: String = DATA_SOURCE,
    ): List<Finding> {
        val file = projectDir.resolve(path).createParentDirectories()
        file.writeText(code.trimIndent())
        return rule.lint(file)
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("banned")
    fun `reports a banned name in production code`(
        id: String,
        rule: BonkiGramBannedName,
        code: String,
    ) {
        val findings = lint(rule, code)

        assertThat(findings).singleElement()
        assertEquals(id, findings.single().id)
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("banned")
    fun `allows a banned name in tests`(
        id: String,
        rule: BonkiGramBannedName,
        code: String,
    ) {
        assertThat(lint(rule, code, path = "core/data/src/test/kotlin/dev/bonki/bonkigram/RepositoryTest.kt"))
            .isEmpty()
        assertThat(lint(rule, code, path = "app/src/testFoss/kotlin/dev/bonki/bonkigram/ServiceTest.kt")).isEmpty()
        assertThat(lint(rule, code, path = "app/src/androidTest/kotlin/dev/bonki/bonkigram/FlowTest.kt")).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(strings = [FEATURE_SOURCE, "app/src/gms/kotlin/dev/bonki/bonkigram/push/Service.kt", DATA_SOURCE])
    fun `checks every production source set`(path: String) {
        assertThat(lint(BonkiGramRunBlocking(), "fun read() = runBlocking { 1 }", path)).singleElement()
    }

    @Test
    fun `reports an import that renames a banned name, whose uses no longer say it`() {
        val code =
            """
            import kotlinx.coroutines.runBlocking as block
            import kotlinx.coroutines.GlobalScope as AppScope

            fun read() = block { 1 }
            fun start() = AppScope.launch { }
            """

        assertThat(lint(BonkiGramRunBlocking(), code)).singleElement()
        assertThat(lint(BonkiGramGlobalScope(), code)).singleElement()
    }

    @Test
    fun `tells a source set by its own folder, wherever the project sits`() {
        val code = "fun read() = runBlocking { 1 }"
        val inTests = "work/src/app/core/data/src/test/kotlin/dev/bonki/bonkigram/RepositoryTest.kt"
        val inProduction = "src/testing/app/core/data/src/main/kotlin/dev/bonki/bonkigram/Repository.kt"

        assertThat(lint(BonkiGramRunBlocking(), code, path = inTests)).isEmpty()
        assertThat(lint(BonkiGramRunBlocking(), code, path = inProduction)).singleElement()
    }

    @Test
    fun `reports a qualified call`() {
        val findings = lint(BonkiGramRunBlocking(), "fun read() = kotlinx.coroutines.runBlocking { 1 }")

        assertThat(findings).singleElement()
    }

    @Test
    fun `reports GlobalScope wherever it is named, not its import`() {
        val code =
            """
            import kotlinx.coroutines.GlobalScope

            val scope = GlobalScope
            fun start() = GlobalScope.launch { }
            """

        assertEquals(2, lint(BonkiGramGlobalScope(), code).size)
    }

    @Test
    fun `allows other names that only look alike`() {
        val code =
            """
            fun composedTitle(parts: List<String>) = parts.joinToString()
            val composed = composedTitle(listOf("a"))
            fun read(block: () -> Int) = block()
            val image = AsyncImage(model = url, contentDescription = null)
            """

        listOf(BonkiGramComposedModifier(), BonkiGramRunBlocking(), BonkiGramSubcomposeAsyncImage()).forEach {
            assertThat(lint(it, code)).isEmpty()
        }
    }

    @Test
    fun `a commented suppression keeps a call that must block`() {
        val code =
            """
            // The caller's thread must have the result before it returns.
            @Suppress("BonkiGramRunBlocking")
            fun onMessage() = runBlocking { 1 }
            """

        assertThat(lint(BonkiGramRunBlocking(), code)).isEmpty()
    }

    @Test
    fun `the message says what to do instead`() {
        val message = lint(BonkiGramComposedModifier(), "val m = Modifier.composed { this }").single().message

        assertTrue(message.startsWith("`composed` "), message)
        assertTrue(message.endsWith("write a Modifier.Node."), message)
    }

    private companion object {
        const val FEATURE_SOURCE = "feature/chat/src/main/kotlin/dev/bonki/bonkigram/feature/chat/ChatScreen.kt"
        const val DATA_SOURCE = "core/data/src/main/kotlin/dev/bonki/bonkigram/core/data/Repository.kt"

        @JvmStatic
        fun banned(): List<Arguments> =
            listOf(
                Arguments.of("BonkiGramGlobalScope", BonkiGramGlobalScope(), "fun start() = GlobalScope.launch { }"),
                Arguments.of("BonkiGramRunBlocking", BonkiGramRunBlocking(), "fun read() = runBlocking { 1 }"),
                Arguments.of(
                    "BonkiGramComposedModifier",
                    BonkiGramComposedModifier(),
                    "fun Modifier.pressed() = composed { this }",
                ),
                Arguments.of(
                    "BonkiGramSubcomposeAsyncImage",
                    BonkiGramSubcomposeAsyncImage(),
                    "@Composable fun Photo(url: String) = SubcomposeAsyncImage(model = url, contentDescription = null)",
                ),
            )
    }
}
