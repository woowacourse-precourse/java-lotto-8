package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PurchaseAmountTest {

    @Test
    @DisplayName("정상적으로 금액 생성")
    void shouldCreatePurchaseAmountSuccessfully() {
        PurchaseAmount money = new PurchaseAmount("3000");

        Assertions.assertThat(money.getPurchaseAmount()).isEqualTo(3000);
        Assertions.assertThat(money.getLottoCount()).isEqualTo(3);
    }

    @Test
    @DisplayName("공백 입력 시 예외 발생")
    void shouldThrowExceptionWhenInputIsEmpty() {
        Assertions.assertThatThrownBy(() -> new PurchaseAmount(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 공백을 입력하였습니다.");
    }

    @Test
    @DisplayName("null 입력 시 예외 발생")
    void shouldThrowExceptionWhenInputIsNull() {
        Assertions.assertThatThrownBy(() -> new PurchaseAmount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 공백을 입력하였습니다.");
    }

    @Test
    @DisplayName("숫자가 아닌 값 입력 시 예외 발생")
    void shouldThrowExceptionWhenInputIsNonNumeric() {
        Assertions.assertThatThrownBy(() -> new PurchaseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력해야 합니다.");
    }

    @Test
    @DisplayName("1000원 미만 입력 시 예외 발생")
    void shouldThrowExceptionWhenAmountIsBelowMinimum() {
        Assertions.assertThatThrownBy(() -> new PurchaseAmount("500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 최소 1000원 이상 입력해야 합니다.");
    }

    @Test
    @DisplayName("1000원 단위가 아닌 금액 입력 시 예외 발생")
    void shouldThrowExceptionWhenAmountIsNotMultipleOfThousand() {
        Assertions.assertThatThrownBy(() -> new PurchaseAmount("2500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 1000원 단위로 입력해야 합니다.");
    }
}
