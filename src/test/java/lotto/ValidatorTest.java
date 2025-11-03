package lotto;

import lotto.Validator.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Validator 클래스 테스트")
class ValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator();
    }

    @Nested
    @DisplayName("구입 금액 입력(inputPurchaseAmount) 테스트")
    class InputPurchaseAmountTest {

        @Test
        @DisplayName("유효한 금액을 입력하면 정상적으로 통과한다.")
        void 유효한_금액_정상_통과() {
            assertThat(validator.inputPurchaseAmount("3000")).isEqualTo(3000);
        }

        @Test
        @DisplayName("숫자가 아닌 값을 입력하면 예외가 발생한다.")
        void 숫자가_아닌_값_예외_발생() {
            assertThatThrownBy(() -> validator.inputPurchaseAmount("abc"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 유효하지 않은 입력 금액입니다.");
        }

        @Test
        @DisplayName("0 또는 음수 금액을 입력하면 예외가 발생한다.")
        void 영_또는_음수_금액_예외_발생() {
            assertThatThrownBy(() -> validator.inputPurchaseAmount("0"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 유효하지 않은 입력 금액입니다.");

            assertThatThrownBy(() -> validator.inputPurchaseAmount("-1000"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 유효하지 않은 입력 금액입니다.");
        }

        @Test
        @DisplayName("1000으로 나누어 떨어지지 않는 금액을 입력하면 예외가 발생한다.")
        void 나누어_떨어지지_않는_금액_예외_발생() {
            assertThatThrownBy(() -> validator.inputPurchaseAmount("1234"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 1000으로 나누어 떨어지는 금액이 아닙니다.");
        }
    }

    @Nested
    @DisplayName("당첨 번호 입력(inputNumberList) 테스트")
    class InputNumberListTest {

        @Test
        @DisplayName("유효한 당첨 번호를 입력하면 정상적으로 통과한다.")
        void 유효한_당첨번호_정상_통과() {
            assertThat(validator.inputNumberList("1,2,3,4,5,6")).containsExactly(1, 2, 3, 4, 5, 6);
        }

        @Test
        @DisplayName("숫자가 아닌 값을 포함하면 예외가 발생한다.")
        void 숫자가_아닌_값_포함_예외_발생() {
            assertThatThrownBy(() -> validator.inputNumberList("1,2,a,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 로또 번호는 쉼표(,)로 구분되어야 합니다.");
        }

        @Test
        @DisplayName("번호가 1~45 범위를 벗어나면 예외가 발생한다.")
        void 범위_벗어난_번호_예외_발생() {
            assertThatThrownBy(() -> validator.inputNumberList("1,2,3,4,5,46"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 로또 번호는 1과 45 사이여야 합니다.");
        }

        @Test
        @DisplayName("로또 번호 개수가 6개가 아니면 예외가 발생한다.")
        void 로또_번호_개수가_6개가_아니면_예외_발생() {
            assertThatThrownBy(() -> validator.inputNumberList("1,2,3,4,5"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        @Test
        @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
        void 로또_번호에_중복된_숫자가_있으면_예외_발생() {
            assertThatThrownBy(() -> validator.inputNumberList("1,2,3,4,5,5"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 로또 번호에 중복된 숫자가 있으면 안됩니다.");
        }
    }

    @Nested
    @DisplayName("보너스 번호 입력(inputBonusNumber) 테스트")
    class InputBonusNumberTest {

        private final int[] winningNumbers = {1, 2, 3, 4, 5, 6};

        @Test
        @DisplayName("유효한 보너스 번호를 입력하면 정상적으로 통과한다.")
        void 유효한_보너스번호_정상_통과() {
            assertThat(validator.inputBonusNumber("7", winningNumbers)).isEqualTo(7);
        }

        @Test
        @DisplayName("숫자가 아닌 값을 입력하면 예외가 발생한다.")
        void 숫자가_아닌_값_예외_발생() {
            assertThatThrownBy(() -> validator.inputBonusNumber("a", winningNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 보너스 번호는 양의 정수여야 합니다.");
        }

        @Test
        @DisplayName("번호가 1~45 범위를 벗어나면 예외가 발생한다.")
        void 범위_벗어난_번호_예외_발생() {
            assertThatThrownBy(() -> validator.inputBonusNumber("46", winningNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 로또 번호는 1과 45 사이여야 합니다.");
        }

        @Test
        @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
        void 보너스_번호_중복_예외_발생() {
            assertThatThrownBy(() -> validator.inputBonusNumber("6", winningNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}