package lotto;

import lotto.domain.Money;
import lotto.error.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @Test
    @DisplayName("유효한 금액으로 Money 객체를 생성한다.")
    void createValidMoney() {
        Money money = new Money(8000);

        assertThat(money.getAmountForCalculation()).isEqualTo(8000);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1000, -100})
    @DisplayName("0원 이하는 예외가 발생한다.")
    void createMoneyWithNonPositive(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_MONEY_POSITIVE.message());
    }

    @ParameterizedTest
    @ValueSource(ints = {500, 1500, 999, 1001})
    @DisplayName("1000원 단위가 아니면 예외가 발생한다.")
    void createMoneyWithInvalidUnit(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_MONEY_UNIT.message());
    }

    @Test
    @DisplayName("로또 구매 개수를 계산한다.")
    void calculateLottoCount() {
        Money money = new Money(8000);

        assertThat(money.calculateLottoCount()).isEqualTo(8);
    }
}
