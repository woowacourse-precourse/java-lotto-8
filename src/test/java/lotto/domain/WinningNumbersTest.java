package lotto.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

public class WinningNumbersTest {

    @Test
    void 보너스가_당첨번호와_중복이면_예외가_발상한다() {
        assertThatThrownBy(() -> new WinningNumbers(Set.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 매칭_카운트_및_보너스_일치_검사() {
        WinningNumbers w = new WinningNumbers(Set.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 20, 30));
        assertThat(w.countMatch(lotto)).isEqualTo(3);
        assertThat(w.isBonusMatched(lotto)).isFalse();
    }
}
