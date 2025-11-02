package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {
    @Test
    void 금액이_1000원으로_나누어_떨어지지_않으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(1234))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액_음수를_입력하면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액_0원을_입력하면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액_1000원_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액에_해당하는_만큼_로또를_발행한다() {
        Money money = new Money(5000);
        assertThat(money.getLottoCount()).isEqualTo(5);
    }

    @Test
    void 구입_금액이_200000원을_초과하면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(201000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구입_금액이_200000원이면_정상_생성() {
        Money money = new Money(200000);
        assertThat(money.getLottoCount()).isEqualTo(200);
    }

    @Test
    void 구입_금액을_조회한다() {
        Money money = new Money(8000);
        assertThat(money.getPurchaseAmount()).isEqualTo(8000);
    }
}
