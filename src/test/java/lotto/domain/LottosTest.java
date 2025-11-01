package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LottosTest {
    @Test
    void 로또_목록_생성() {
        PurchasePrice purchasePrice = new PurchasePrice(8000);
        Lottos lottos = new Lottos(purchasePrice.calculateLottoCount());
        assertThat(lottos.getLottos().size()).isEqualTo(8);
    }

}
