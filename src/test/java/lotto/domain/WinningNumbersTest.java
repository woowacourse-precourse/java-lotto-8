package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {

    @Test
    @DisplayName("당첨 번호는 정확히 6개가 아니면 예외")
    void sizeMustBeSix() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6,7), 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("당첨 번호 각 숫자는 1~45 범위를 벗어나면 예외")
    void winningNumbersMustBeInRange() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(0,2,3,4,5,6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,46), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("당첨 번호에 중복이 있으면 예외")
    void winningNumbersMustBeUnique() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("보너스 번호는 1~45 범위를 벗어나면 예외")
    void bonusMustBeInRange() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복이면 예외")
    void bonusMustNotDuplicateWinningNumbers() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("내부 당첨 번호는 오름차순으로 보관되며 불변이다")
    void internalNumbersAreSortedAndUnmodifiable() {
        WinningNumbers w = new WinningNumbers(List.of(45,1,30,10,3,7), 8);
        assertThat(w.getNumbers()).containsExactly(1,3,7,10,30,45);
        assertThatThrownBy(() -> w.getNumbers().add(99))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("일치 개수와 보너스 일치 여부를 계산할 수 있다")
    void canCountMatchesAndBonus() {
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        Lotto lotto1 = new Lotto(List.of(1,2,3,10,11,12)); // 3개 일치
        Lotto lotto2 = new Lotto(List.of(2,3,4,5,6,7));    // 5개 + 보너스
        Lotto lotto3 = new Lotto(List.of(10,20,30,40,41,42)); // 0개

        assertThat(w.countMatches(lotto1)).isEqualTo(3);
        assertThat(w.countMatches(lotto2)).isEqualTo(5);
        assertThat(w.isBonusMatched(lotto2)).isTrue();
        assertThat(w.countMatches(lotto3)).isEqualTo(0);
        assertThat(w.isBonusMatched(lotto3)).isFalse();
    }
}
