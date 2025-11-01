package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.domain.vo.Money;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @Test
    void 구입_금액이_정상일_때_로또_수_계산() {
        Money money = new Money(8_000);
        assertThat(money.lottoCount()).isEqualTo(8);
    }

    @Test
    void 구입_금액이_1000원_단위가_아니면_예외() {
        assertThatThrownBy(() -> new Money(8_500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액이_0_이하면_예외() {
        assertThatThrownBy(() -> new Money(0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Money(-1_000))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

