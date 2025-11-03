package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    @Test
    @DisplayName("구입 금액: 숫자만, 1,000원 이상, 1,000원 단위")
    void validate_purchase_amount() {
        assertThat(InputValidator.validatePurchaseAmount("8000")).isEqualTo(8000);

        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("7500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("당첨 번호 파싱: 쉼표 구분, 숫자만")
    void validate_winning_numbers() {
        List<Integer> nums = InputValidator.validateWinningNumbers("1,2,3,4,5,6");
        assertThat(nums).containsExactly(1,2,3,4,5,6);

        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,a,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("보너스 번호: 숫자, 1~45 범위")
    void validate_bonus_number() {
        assertThat(InputValidator.validateBonusNumber("7")).isEqualTo(7);
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("x"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
