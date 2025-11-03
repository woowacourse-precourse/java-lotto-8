package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class MoneyTest {

    @Test
    @DisplayName("금액이 1000원 미만이면 예외")
    void amount_less_than_1000_throws() {
        assertThatThrownBy(() -> new Money(999))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1000원 이상");
    }

    @Test
    @DisplayName("금액이 1000원 단위가 아니면 예외")
    void not_multiple_of_1000_throws() {
        assertThatThrownBy(() -> new Money(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1000원 단위");
    }

    @Test
    @DisplayName("티켓 장수는 금액/1000")
    void ticket_count() {
        Money money = new Money(8000);
        assertThat(money.getTicketCount()).isEqualTo(8);
    }

    @Test
    @DisplayName("수익률 계산")
    void rate() {
        Money money = new Money(8000);
        double rate = money.calculateRate(5000);
        assertThat(rate).isCloseTo(62.5, within(0.0001));
    }
}