package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.helper.TestLottoFactory;
import org.junit.jupiter.api.Test;

class LottosTest {

    @Test
    void 랭크_매칭() {
        Lotto lotto = TestLottoFactory.create(1, 2, 3, 4, 5, 6);
        Lottos lottos = new Lottos(
                List.of(lotto, TestLottoFactory.create(1, 2, 3, 4, 5, 7)));

        MatchedResult matchedResult = lottos.matchAll(new WinningLottos(lotto, new LottoNumber(7)));

        assertThat(matchedResult).isEqualTo(new MatchedResult(List.of(Rank.FIRST, Rank.SECOND)));
    }
}