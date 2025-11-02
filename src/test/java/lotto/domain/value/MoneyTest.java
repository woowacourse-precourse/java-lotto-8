package lotto.domain.value;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @DisplayName("유효한 금액으로 Money 객체를 생성한다")
    @Test
    void createMoneyWithValidAmount() {
        Money money = new Money(5000);

        assertThat(money.getAmount()).isEqualTo(5000);
    }

    @DisplayName("1,000원 단위가 아닌 금액은 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {500, 1500, 2100, 999, 10001})
    void createMoneyWithInvalidUnit(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("음수 금액은 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {-1000, -5000, -1})
    void createMoneyWithNegativeAmount(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 음수일 수 없습니다.");
    }

    @DisplayName("0원으로 Money 객체를 생성한다")
    @Test
    void createMoneyWithZero() {
        Money money = new Money(0);

        assertThat(money.getAmount()).isEqualTo(0);
    }

    @DisplayName("구매 가능한 로또 수량을 계산한다")
    @Test
    void calculateLottoCount() {
        Money money = new Money(5000);

        assertThat(money.calculateLottoCount()).isEqualTo(5);
    }

    @DisplayName("다양한 금액에 대해 로또 수량을 정확히 계산한다")
    @Test
    void calculateLottoCountForVariousAmounts() {
        assertThat(new Money(1000).calculateLottoCount()).isEqualTo(1);
        assertThat(new Money(8000).calculateLottoCount()).isEqualTo(8);
        assertThat(new Money(10000).calculateLottoCount()).isEqualTo(10);
        assertThat(new Money(0).calculateLottoCount()).isEqualTo(0);
    }

    @DisplayName("getAmount()는 생성시 입력한 금액을 반환한다")
    @Test
    void getAmount() {
        Money money = new Money(14000);

        assertThat(money.getAmount()).isEqualTo(14000);
    }
}
