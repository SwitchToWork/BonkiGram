package dev.bonki.bonkigram.detekt

import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.RuleSet
import io.gitlab.arturbosch.detekt.api.RuleSetProvider

/** The `bonkigram` detekt rule set; its defaults live in `config/config.yml` of this jar. */
class BonkiGramRuleSetProvider : RuleSetProvider {
    override val ruleSetId: String = "bonkigram"

    override fun instance(config: Config): RuleSet =
        RuleSet(
            ruleSetId,
            listOf(
                BonkiGramHardcodedToken(config),
                BonkiGramMotionDefault(config),
                BonkiGramGlobalScope(config),
                BonkiGramRunBlocking(config),
                BonkiGramComposedModifier(config),
                BonkiGramSubcomposeAsyncImage(config),
                BonkiGramPlatformLinks(config),
            ),
        )
}
