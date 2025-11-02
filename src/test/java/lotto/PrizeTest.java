package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PrizeTest {

    @DisplayName("로또번호가 6개 일치하면 1등이다")
    @Test
    void 로또번호가_6개_일치하면_1등() {
        Prize prize = Prize.from(6, false);

        assertThat(prize).isEqualTo(Prize.FIRST);
    }

    @DisplayName("로또번호가 5개 일치하고 보너스가 일치하면 2등이다")
    @Test
    void 로또번호가_5개_일치_보너스_일치하면_2등() {
        Prize prize = Prize.from(5, true);

        assertThat(prize).isEqualTo(Prize.SECOND);
    }

    @DisplayName("로또번호가 5개 일치하고 보너스가 불일치하면 3등이다")
    @Test
    void 로또번호가_5개_일치_보너스_불일치하면_3등() {
        Prize prize = Prize.from(5, false);

        assertThat(prize).isEqualTo(Prize.THIRD);
    }

    @DisplayName("로또번호가 4개 일치하면 4등이다")
    @Test
    void 로또번호가_4개_일치하면_4등() {
        Prize prize = Prize.from(4, false);

        assertThat(prize).isEqualTo(Prize.FOURTH);
    }

    @DisplayName("로또번호가 4개 일치하고 보너스가 있어도 4등이다")
    @Test
    void 로또번호가_4개_일치_보너스_있어도_4등() {
        Prize prize = Prize.from(4, true);

        assertThat(prize).isEqualTo(Prize.FOURTH);
    }

    @DisplayName("로또번호가 3개 일치하면 5등이다")
    @Test
    void 로또번호가_3개_일치하면_5등() {
        Prize prize = Prize.from(3, false);

        assertThat(prize).isEqualTo(Prize.FIFTH);
    }

    @DisplayName("로또번호가 2개 이하 일치하면 꽝이다")
    @Test
    void 로또번호가_2개_이하_일치하면_꽝() {
        assertThat(Prize.from(2, false)).isEqualTo(Prize.NONE);
        assertThat(Prize.from(1, false)).isEqualTo(Prize.NONE);
        assertThat(Prize.from(0, false)).isEqualTo(Prize.NONE);
    }

    @DisplayName("MatchResult로 Prize를 찾을 수 있다")
    @Test
    void MatchResult로_Prize를_찾는다() {
        MatchResult result = new MatchResult(5, true);

        Prize prize = Prize.from(result);

        assertThat(prize).isEqualTo(Prize.SECOND);
    }


}