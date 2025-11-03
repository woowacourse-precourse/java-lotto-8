package lotto;

import lotto.domain.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MoneyTest {
    @Test
    @DisplayName("Money 생성 시 유효성 검증이 진행되고 금액과 로또가격이 만들어진다.")
    void Money_생성_시_유효성_검증_및_금액_로또가격_제공() {
        Money money = new Money(1000);

        assertThat(money.amount()).isEqualTo(1000);
        assertThat(money.lottoPrice()).isEqualTo(1000);
    }
}
