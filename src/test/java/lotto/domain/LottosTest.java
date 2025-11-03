package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class LottosTest {
    private static final int VALID_MONEY = 5000;
    private static final int LOTTO_PER_VALID_MONEY = 5;

    @Test
    void 총_5000원으로_로또를_사면_5장_살_수_있다() {
        Money money = Money.from(VALID_MONEY);
        Lottos lottos = Lottos.buy(money);

        int count = lottos.count();

        assertThat(count).isEqualTo(LOTTO_PER_VALID_MONEY);
    }
}
