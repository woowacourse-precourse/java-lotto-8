package lotto.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class MoneyTest {
    @Test
    void 금액이_0이하이면_예외가_발생() {
        assertThatThrownBy(() -> Money.from(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
    }

    @Test
    void 금액이_1000원_단위가_아니면_예외가_발생() {
        assertThatThrownBy(() -> Money.from(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @Test
    void 구입금액에_따라_로또_장수를_계산() {
        Money money = Money.from(8000);
        assertThat(money.calculateTicketCount()).isEqualTo(8);
    }
}
