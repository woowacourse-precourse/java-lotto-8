package lotto;

import lotto.domain.Lotto;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class WinningNumbersTest {
    @Test
    @DisplayName("보너스 번호가 당첨 6개와 중복이면 예외")
    void bonusCannotDuplicate() {
        assertThatThrownBy(() ->
                new WinningNumbers(Arrays.asList(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("매칭 개수와 보너스 일치 여부 계산")
    void countMatchesAndBonus() {
        WinningNumbers winning = new WinningNumbers(
                Arrays.asList(1, 2, 3, 4, 5, 6), 7);

        Lotto t1 = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6)); // 6매치
        Lotto t2 = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 7)); // 5+보너스
        Lotto t3 = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 8)); // 5

        assertThat(winning.countMatches(t1)).isEqualTo(6);
        assertThat(winning.isBonusMatched(t1)).isFalse();

        assertThat(winning.countMatches(t2)).isEqualTo(5);
        assertThat(winning.isBonusMatched(t2)).isTrue();

        assertThat(winning.countMatches(t3)).isEqualTo(5);
        assertThat(winning.isBonusMatched(t3)).isFalse();
    }
}
