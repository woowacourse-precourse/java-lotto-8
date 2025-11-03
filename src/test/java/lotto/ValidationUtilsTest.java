package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.ValidationUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ValidationUtilsTest {

    @DisplayName("구입 금액 테스트.")
    @Test
    void validateMoneyTest() {
        assertThatThrownBy(() -> ValidationUtils.validateMoney(999))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ValidationUtils.validateMoney(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("범위 테스트")
    @Test
    void validateNumberRangeTest() {
        assertThatThrownBy(() -> ValidationUtils.validateNumberRange(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ValidationUtils.validateNumberRange(46))
                .isInstanceOf(IllegalArgumentException.class);

    }

    @DisplayName("당첨 번호 테스트")
    @Test
    void validateWinningNumbersTest() {
        assertThatThrownBy(() -> ValidationUtils.validateWinningNumbers(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ValidationUtils.validateWinningNumbers(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ValidationUtils.validateWinningNumbers(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호 검증 테스트")
    @Test
    void validateBonusDuplicateTest() {
        assertThatThrownBy(() -> ValidationUtils.validateNumberRange(0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> ValidationUtils.validateBonusDuplicate(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class);

    }
}
