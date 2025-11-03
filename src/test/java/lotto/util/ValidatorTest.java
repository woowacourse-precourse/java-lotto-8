package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class ValidatorTest {

    // 1. 구입 금액 테스트
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"1001", "2500"})
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 숫자가 아니면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "1000a", ""}) // 빈 문자열("") 테스트 추가
    void 구입_금액이_숫자가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 0원이면 예외 발생")
    @Test
    void 구입_금액이_0원이면_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상 구입 금액은 통과")
    @Test
    void 정상_구입_금액은_테스트_통과() {
        // 예외가 발생하지 않음을 테스트
        assertThatCode(() -> Validator.validatePurchaseAmount("8000"))
                .doesNotThrowAnyException();
    }


    // 2. 당첨 번호 테스트
    @DisplayName("당첨 번호가 6개가 아니면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4,5,6,7"})
    void 당첨_번호가_6개가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> Validator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 숫자가 아닌 값이 있으면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,a,5,6", "1,2,3, ,5,6"}) // 공백 테스트
    void 당첨_번호에_숫자가_아닌_값이_있으면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> Validator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외 발생")
    @Test
    void 당첨_번호에_중복이_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 범위(1~45) 밖의 숫자가 있으면 예외 발생")
    @Test
    void 당첨_번호에_범위_밖의_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상 당첨 번호는 통과")
    @Test
    void 정상_당첨_번호는_테스트_통과() {
        assertThatCode(() -> Validator.validateWinningNumbers("1,2,3,4,5,6"))
                .doesNotThrowAnyException();
    }


    // 3. 보너스 번호 테스트
    @DisplayName("보너스 번호가 숫자가 아니면 예외 발생")
    @Test
    void 보너스_번호가_숫자가_아니면_에외가_발생한다() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("a", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 범위(1~45) 밖이면 예외 발생")
    @Test
    void 보너스_번호가_범위_밖이면_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("46", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("6", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상 보너스 번호는 통과")
    @Test
    void 정상_보너스_번호는_테스트_통과() {
        assertThatCode(() -> Validator.validateBonusNumber("7", List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();
    }
}