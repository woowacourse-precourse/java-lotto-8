package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ResultEvaluatorTest {

    @DisplayName("로또 번호가 6개 일치하면 1등이다")
    @Test
    void 여섯개_일치하면_1등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Rank rank = ResultEvaluator.evaluate(lotto, winning, bonus);
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 + 보너스 일치면 2등이다")
    @Test
    void 다섯개_보너스_일치_2등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Rank rank = ResultEvaluator.evaluate(lotto, winning, bonus);
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치면 3등이다")
    @Test
    void 다섯개만_일치_3등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 9));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Rank rank = ResultEvaluator.evaluate(lotto, winning, bonus);
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치면 4등이다")
    @Test
    void 네개_일치_4등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 9, 10));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Rank rank = ResultEvaluator.evaluate(lotto, winning, bonus);
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치면 5등이다")
    @Test
    void 세개_일치_5등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Rank rank = ResultEvaluator.evaluate(lotto, winning, bonus);
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 일치면 꽝(NONE)이다")
    @Test
    void 두개_이하_꽝() {
        Lotto lotto = new Lotto(List.of(1, 2, 10, 11, 12, 13));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Rank rank = ResultEvaluator.evaluate(lotto, winning, bonus);
        assertThat(rank).isEqualTo(Rank.NONE);
    }
}
