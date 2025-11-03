package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class LottosTest {

    private Lottos lottos;

    @Test
    void 구매한_로또_수량을_구할_수_있다() {
        // given
        Lottos lottos = createLottos(List.of(
                List.of(1, 2, 3, 4, 5, 6),
                List.of(7, 8, 9, 10, 11, 12)
        ));
        // when
        int purchasedQuantity = lottos.getPurchasedQuantity();
        // then
        assertThat(purchasedQuantity).isEqualTo(2);
    }

    @Test
    void 구매한_로또_금액을_구할_수_있다() {
        // given
        Lottos lottos = createLottos(List.of(
                List.of(1, 2, 3, 4, 5, 6),
                List.of(7, 8, 9, 10, 11, 12),
                List.of(13, 14, 15, 16, 17, 18),
                List.of(19, 20, 21, 22, 23, 24),
                List.of(25, 26, 27, 28, 29, 30)
        ));
        // when
        int purchasedAmount = lottos.getPurchasedAmount();
        // then
        assertThat(purchasedAmount).isEqualTo(5000);
    }

    private Lottos createLottos(List<List<Integer>> lottos) {
        return new Lottos(lottos.stream()
                .map(Lotto::new)
                .toList()
        );
    }
}
