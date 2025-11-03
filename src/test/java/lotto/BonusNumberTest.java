package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BonusNumberTest {
    @Test
    @DisplayName("보너스 번호가 1보다 작으면 예외가 발생한다")
    void bonus_number_less_than_minimum() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        
        assertThatThrownBy(() -> new BonusNumber(0, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("보너스 번호가 45보다 크면 예외가 발생한다")
    void bonus_number_greater_than_maximum() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        
        assertThatThrownBy(() -> new BonusNumber(46, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    void bonus_number_duplicates_with_winning_numbers() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        
        assertThatThrownBy(() -> new BonusNumber(6, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

