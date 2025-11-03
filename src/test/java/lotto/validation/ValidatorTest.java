package lotto.validation;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    private final Validator validator = new Validator();

    @DisplayName("구입 금액으로 정수가 아닌 값을 입력 받았을 때 예외 발생")
    @Test
    void validate_NotInteger_Test() {
        String input = "abc";
        assertThatThrownBy(() -> validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 정수만 입력 가능합니다.");
    }

    @DisplayName("0원보다 작은 값이 입력될 시 예외 발생")
    @Test
    void under_0_purchase_amount_test(){
        String input = "-2000";
        assertThatThrownBy(() -> validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 양의 정수만 입력 가능합니다.");
    }


    @DisplayName("1000원 단위로 입력되지 않을 시 예외 발생")
    @Test
    void not_1000_unit_purchase_amount_test(){
        String input = "2500";
        assertThatThrownBy(() -> validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위로만 입력 가능합니다.");
    }

    @DisplayName("당첨 번호가 정수가 아닐시 예외 발생")
    @Test
    void validate_winning_numbers_test() {
        String input = "1,2,3,4,5,a";
        assertThatThrownBy(() -> validator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 정수만 입력할 수 있습니다.");
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어날 때, 예외 발생")
    @Test
    void validate_winning_numbers_out_of_range_throws_exception_test() {
        String input = "0, 2, 3, 4, 5, 6";
        assertThatThrownBy(() -> validator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 1과 45사이의 정수입니다.");
    }

    @DisplayName("당첨 번호가 중복일 때, 예외 발생")
    @Test
    void validate_is_duplicated_test() {
        String input = "0, 2, 3, 4, 5, 6";
        assertThatThrownBy(() -> validator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 1과 45사이의 정수입니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복될 때 예외 발생")
    @Test
    void compare_winning_and_bonus_is_not_duplicated() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        String bonusNumber = "6";
        assertThatThrownBy(() -> validator.compareBonusWithWinning(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호와 보너스 번호는 중복 될 수 없습니다.");
    }
}