package lotto;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.InputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class InputViewTest {
    @ParameterizedTest
    @ValueSource(strings = {" ", ""})
    @DisplayName("금액 입력이 비어있으면 오류를 반환한다.")
    void throwsException_whenInputIsEmpty(String input) {
        assertThatThrownBy(() -> InputValidator.validatePurchase(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1000원", "-"})
    @DisplayName("금액 입력이 숫자가 아니면 오류를 반환한다.")
    void throwsException_whenInputIsNotNumeric(String input) {
        assertThatThrownBy(() -> InputValidator.validatePurchase(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1100", "5500"})
    @DisplayName("금액 입력이 천 단위가 아니면 오류를 반환한다.")
    void throwsException_whenInputIsNotUnitOfThousand(String input) {
        assertThatThrownBy(() -> InputValidator.validatePurchase(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1000", "90000"})
    @DisplayName("입력값이 숫자일 경우 예외를 던지지 않는다.")
    void doesNotThrow_whenInputIsUnitOfThousand(String input) {
        assertThatCode(() -> InputValidator.validatePurchase(input))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "46"})
    @DisplayName("로또(보너스) 번호는 1부터 45 사이의 숫자여야 한다.")
    void throwsException_whenInputIsNotLottoRange(String input) {
        assertThatThrownBy(() -> InputValidator.validateNumber(input, "당첨(보너스)"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]")
                .hasMessageContaining("당첨(보너스)");
    }

    @Test
    @DisplayName("로또 당첨 번호는 중복될 수 없다.")
    void throwsException_whenDuplicateNumber() {
        assertThatThrownBy(() -> InputValidator.validateDuplicateLottoWinningNumbers(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("로또 당첨 번호와 보너스 번호는 중복될 수 없다.")
    void throwsException_whenDuplicateBonusNumber() {
        assertThatThrownBy(() -> InputValidator.validateDuplicateBonusNumber(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
