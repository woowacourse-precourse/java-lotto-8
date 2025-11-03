package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {

    @Test
    void 당첨번호는_6개여야_한다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스는_본번호와_중복될_수_없다() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 매칭_개수_및_보너스_매칭_동작() {
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        assertThat(w.matchCount(new Lotto(List.of(1,2,3,14,22,45)))).isEqualTo(3);
        assertThat(w.bonusMatched(new Lotto(List.of(7,8,9,10,11,12)))).isTrue();
    }
}
