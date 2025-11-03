package lotto.validator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class ValidatorTest extends NsTest {

    @Test
    @DisplayName("숫자 형태의 문자열 입력 시 정수로 정상 변환된다.")
    void 구입금액_정상입력() {
        assertSimpleTest(() -> {
            int amount = Validator.validatePurchaseBill("8000");
            assertThat(amount).isEqualTo(8000);
        });
    }

    @Test
    @DisplayName("구입 금액이 숫자가 아닌 경우 IllegalArgumentException 발생")
    void 구입금액_문자입력_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validatePurchaseBill("abc"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("숫자여야 합니다");
        });
    }

    @Test
    @DisplayName("구입 금액이 0 이하인 경우 IllegalArgumentException 발생")
    void 구입금액_음수_또는_0_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validatePurchaseBill("0"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("양수여야 합니다");

            assertThatThrownBy(() -> Validator.validatePurchaseBill("-500"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("양수여야 합니다");
        });
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아닌 경우 IllegalArgumentException 발생")
    void 구입금액_단위_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validateTicketBill(2500))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1000원 단위여야 합니다");
        });
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위인 경우 정상 통과된다.")
    void 구입금액_단위_정상() {
        assertSimpleTest(() -> {
            Validator.validateTicketBill(3000); // 예외 없음
        });
    }

    @Override
    protected void runMain() {
        // 테스트 대상 없음 (NsTest 필수 오버라이드)
    }

    @Test
    @DisplayName("정상적인 당첨 번호와 보너스 번호 입력 시 예외가 발생하지 않는다.")
    void 정상입력() {
        assertSimpleTest(() -> {
            Validator.validateWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        });
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외 발생")
    void 당첨번호_개수_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validateWinningNumbers(List.of(1, 2, 3, 4, 5), 6))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("6개");
        });
    }

    @Test
    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외 발생")
    void 당첨번호_중복_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validateWinningNumbers(List.of(1, 2, 3, 3, 4, 5), 6))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("중복");
        });
    }

    @Test
    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외 발생")
    void 당첨번호_범위_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validateWinningNumbers(List.of(0, 2, 3, 4, 5, 6), 7))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1~45");
            assertThatThrownBy(() -> Validator.validateWinningNumbers(List.of(1, 2, 3, 4, 5, 99), 7))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1~45");
        });
    }

    @Test
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외 발생")
    void 보너스번호_범위_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validateWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 0))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("보너스 번호");
        });
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    void 보너스번호_중복_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> Validator.validateWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("중복");
        });
    }

}
