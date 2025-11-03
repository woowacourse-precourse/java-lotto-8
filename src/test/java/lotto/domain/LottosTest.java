package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {
    @Test
    @DisplayName("로또 목록을 생성한다.")
    void 로또_목록_생성() {
        PurchasePrice purchasePrice = new PurchasePrice(8000);
        Lottos lottos = new Lottos(purchasePrice.calculateLottoCount());
        assertThat(lottos.getLottos().size()).isEqualTo(8);
    }
}
