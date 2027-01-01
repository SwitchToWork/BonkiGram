package dev.bonki.bonkigram.detekt

import io.gitlab.arturbosch.detekt.api.Config

/** Reports Coil's `SubcomposeAsyncImage` in production code (`docs/PERFORMANCE.md` §4, "Images"). */
class BonkiGramSubcomposeAsyncImage(
    config: Config = Config.empty,
) : BonkiGramBannedName(
        config,
        id = "BonkiGramSubcomposeAsyncImage",
        banned = "SubcomposeAsyncImage",
        reason =
            "subcomposes each image's loading, success and error content in layout, which a list pays for every " +
                "row: use AsyncImage with placeholder and error painters.",
        callsOnly = true,
    )
