package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    @Test
    @DisplayName("Lotto with more than 6 numbers throws exception")
    void lotto_numbers_exceed_6() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Lotto with duplicate numbers throws exception")
    void lotto_with_duplicate_numbers() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("Lotto numbers out of range 1-45 throw exception")
    void validate_range() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 and 45");

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 and 45");
    }

    @Test
    @DisplayName("Count matching numbers with winning numbers")
    void count_match() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 7, 8, 9);

        int matchCount = lotto.countMatch(winningNumbers);

        assertThat(matchCount).isEqualTo(3);
    }

    @Test
    @DisplayName("Check if lotto contains bonus number")
    void contains_bonus() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.containsBonus(1)).isTrue();
        assertThat(lotto.containsBonus(7)).isFalse();
    }

    @Test
    @DisplayName("Get lotto numbers")
    void get_numbers() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        List<Integer> numbers = lotto.getNumbers();

        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("CI Failure Analysis Test - intentional failure")
    void intentional_failure_for_ci_test() {
        // This test is intentionally failing to trigger CI Failure Analysis
        assertThat(1 + 1).isEqualTo(3);
    }
}