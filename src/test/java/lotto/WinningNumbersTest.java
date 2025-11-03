package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import java.util.List;
import java.util.Set;

class WinningNumbersTest {
    @Test void matched_and_bonus() {
        WinningNumbers w = new WinningNumbers(Set.of(1,2,3,4,5,6), 7);
        Lotto t = new Lotto(List.of(1,2,3,4,5,7)); // 5개 + 보너스
        assertThat(w.matchedCount(t)).isEqualTo(5);
        assertThat(w.isBonusHit(t)).isTrue();
    }
    @Test void invalid_bonus_overlap() {
        assertThatThrownBy(() -> new WinningNumbers(Set.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
