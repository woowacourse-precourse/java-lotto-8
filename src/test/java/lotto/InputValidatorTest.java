package lotto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {
    private InputValidator validator;

    @BeforeEach
    void setUp() {
        validator = new InputValidator();
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1500", "2300", "999"})
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> validator.validatePurchaseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("올바른 구입 금액을 검증한다.")
    @Test
    void 올바른_구입_금액을_검증한다() {
        int amount = validator.validatePurchaseAmount("8000");
        assertThat(amount).isEqualTo(8000);
    }

    @DisplayName("당첨 번호를 파싱한다.")
    @Test
    void 당첨_번호를_파싱한다() {
        List<Integer> numbers = validator.validateWinningNumbers("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("보너스 번호를 검증한다.")
    @Test
    void 보너스_번호를_검증한다() {
        int bonusNumber = validator.validateBonusNumber("7");
        assertThat(bonusNumber).isEqualTo(7);
    }
}