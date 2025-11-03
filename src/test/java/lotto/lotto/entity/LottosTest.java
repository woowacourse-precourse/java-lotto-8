package lotto.lotto.entity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class LottosTest {
    static final Lotto A = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @Test
    void 로또_발행() {
        // given
        Money money = Money.of(2000L);
        LottoPurchaseResult predict = LottoPurchaseResult.of(List.of(A, A));

        // when
        Lottos lottos = Lottos.purchase(money, () -> List.of(1, 2, 3, 4, 5, 6));
        LottoPurchaseResult value = lottos.purchaseResult();

        // then
        Assertions.assertThat(value).isEqualTo(predict);
    }

}