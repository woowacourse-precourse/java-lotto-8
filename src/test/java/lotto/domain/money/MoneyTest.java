package lotto.domain.money;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.constant.ErrorMessage;
import lotto.dto.request.PurchaseMoneyDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MoneyTest {
    @Test
    @DisplayName("정상 금액이면 구입 가능한 로또 개수를 반환한다")
    void validMoneyReturnsCount() {
        Money money = Money.from(PurchaseMoneyDto.from("8000"));
        assertThat(money.getNumberOfLottoCount()).isEqualTo(8);
    }

    @Test
    @DisplayName("숫자가 아니면 예외가 발생한다")
    void nonNumericThrows() {
        assertThatThrownBy(() -> Money.from(PurchaseMoneyDto.from("1o00")))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining(ErrorMessage.ERROR_PRE_MESSAGE);
    }

    @Test
    @DisplayName("0 미만이면 예외가 발생한다")
    void nonPositiveThrows() {
        assertThatThrownBy(() -> Money.from(PurchaseMoneyDto.from("-1000")))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining(ErrorMessage.ERROR_PRE_MESSAGE);
    }

    @Test
    @DisplayName("1000원 단위가 아니면 예외가 발생한다")
    void nonUnitThrows() {
        assertThatThrownBy(() -> Money.from(PurchaseMoneyDto.from("1500")))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining(ErrorMessage.ERROR_PRE_MESSAGE);
    }
}
