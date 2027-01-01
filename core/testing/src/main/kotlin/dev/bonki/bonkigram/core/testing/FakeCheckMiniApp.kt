package dev.bonki.bonkigram.core.testing

import dev.bonki.bonkigram.core.domain.usecase.CheckMiniApp
import dev.bonki.bonkigram.core.domain.usecase.MiniAppCheck

/** [CheckMiniApp] answering [answer], Mini Apps off at first as by default; records the bots asked about. */
class FakeCheckMiniApp(
    var answer: MiniAppCheck = MiniAppCheck.MiniAppsOff,
) : CheckMiniApp {
    val asked = mutableListOf<Long>()

    override suspend fun check(botUserId: Long): MiniAppCheck {
        asked += botUserId
        return answer
    }
}
