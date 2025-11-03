package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class ValidationTest {

    @Nested
    @DisplayName("validateAmount")
    class ValidateAmountTest {

        @Test
        @DisplayName("정상 입력: 8000원 -> 8 반환")
        void amountOk() {
            int count = Validation.validateAmount("8000");
            assertThat(count).isEqualTo(8);
        }

        @ParameterizedTest(name = "비정상 금액은 예외")
        @ValueSource(strings = {"", " ", "abc", "-1000", "999", "1500"})
        void amountBad(String input) {
            assertThatThrownBy(() -> Validation.validateAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }
    }

    @Nested
    @DisplayName("validateUserNumbers")
    class ValidateUserNumbersTest {

        @Test
        @DisplayName("정상 입력: \",\" 와 공백 포함 정수 6개  문자열 -> 정수 리스트 반환")
        void userNumbersOk() {
            List<Integer> nums = Validation.validateUserNumbers(" 1, 5, 10, 23, 33, 45 ");
            assertThat(nums).containsExactlyInAnyOrder(1, 5, 10, 23, 33, 45);
        }

        @ParameterizedTest(name = "개수 오류: 6개가 아니면 예외")
        @ValueSource(strings = {
                "1,2,3,4,5",
                "1,2,3,4,5,6,7"
        })
        void sizeNotSix(String input) {
            assertThatThrownBy(() -> Validation.validateUserNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @ParameterizedTest(name = "범위 오류: 1~45 이외 값 존재")
        @ValueSource(strings = {
                "0,2,3,4,5,6",
                "1,2,3,4,5,46",
        })
        void outOfRange(String input) {
            assertThatThrownBy(() -> Validation.validateUserNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("중복 값이 있으면 예외")
        void duplicated() {
            assertThatThrownBy(() -> Validation.validateUserNumbers("1,2,2,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("숫자가 아니면 예외")
        void notNumber() {
            assertThatThrownBy(() -> Validation.validateUserNumbers("1,2,a,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("validateBonusNumber")
    class ValidateBonusNumberTest {

        @Test
        @DisplayName("정상 입력: 1~45, 당첨 번호와 겹치지 않음")
        void bonusOk() {
            int bonus = Validation.validateBonusNumber("7", List.of(1, 2, 3, 4, 5, 6));
            assertThat(bonus).isEqualTo(7);
        }

        @Test
        @DisplayName("범위 밖이면 예외")
        void bonusOutOfRange() {
            assertThatThrownBy(
                    () -> Validation.validateBonusNumber("46", List.of(1, 2, 3, 4, 5, 6)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("당첨 번호와 중복이면 예외")
        void bonusDuplicated() {
            assertThatThrownBy(() -> Validation.validateBonusNumber("6", List.of(1, 2, 3, 4, 5, 6)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("숫자가 아니면 예외")
        void bonusNotNumber() {
            assertThatThrownBy(
                    () -> Validation.validateBonusNumber("abc", List.of(1, 2, 3, 4, 5, 6)))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
