package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchaseAmountTest {

    @DisplayName("구입금액 입력이 1000의 배수인 경우 정상 생성")
    @ParameterizedTest()
    @ValueSource(strings = {"1000", "2000"})
    void 구입금액_입력이_1000의_배수인_경우_정상_생성(String input) {
        assertThatCode(() -> PurchaseAmount.from(input))
                .doesNotThrowAnyException();
    }

    @DisplayName("구입금액이 공백인 경우 예외발생")
    @ParameterizedTest()
    @ValueSource(strings = {"", " ", "\t", "\n"})
    void 구입금액이_공백인_경우_예외발생(String input) {
        Assertions.assertThatThrownBy(() -> PurchaseAmount.from(input))
                .hasMessage("[ERROR] 구입금액은 공백일 수 없습니다.");
    }

    @DisplayName("구입금액이 숫자로만 이루어지지 않는 경우 예외발생")
    @ParameterizedTest()
    @ValueSource(strings = {"1OOO", "-1000", "1000.0", "1,000", "1_000"})
    void 구입금액이_숫자로만_이루어지지_않는_경우_예외발생(String input) {
        Assertions.assertThatThrownBy(() -> PurchaseAmount.from(input))
                .hasMessage("[ERROR] 구입금액은 숫자(0-9)만으로 이루어져야 합니다.");
    }

    @DisplayName("구입금액이 int범위가 아닌 경우 예외발생")
    @ParameterizedTest()
    @ValueSource(strings = {"2147483648"})
    void 구입금액이_int범위가_아닌_경우_예외발생(String input) {
        Assertions.assertThatThrownBy(() -> PurchaseAmount.from(input))
                .hasMessage("[ERROR] 구입금액은 int 범위 안에서 입력해주세요.");
    }

    @DisplayName("구입금액이 양수가 아닌 경우 예외발생")
    @ParameterizedTest()
    @ValueSource(ints = {-1, 0})
    void 구입금액이_양수가_아닌_경우_예외발생(int value) {
        Assertions.assertThatThrownBy(() -> PurchaseAmount.of(value))
                .hasMessage("[ERROR] 구입 금액은 0보다 커야 합니다.");
    }

    @DisplayName("구입금액이 1000으로 나누어 떨어지지 않는 경우 예외발생")
    @ParameterizedTest()
    @ValueSource(ints = {1, 10, 100, 1001})
    void 구입금액이_1000으로_나누어_떨어지지_않는_경우_예외발생(int value) {
        Assertions.assertThatThrownBy(() -> PurchaseAmount.of(value))
                .hasMessage("[ERROR] 구입 금액은 1000으로 나누어 떨어져야합니다.");
    }
}