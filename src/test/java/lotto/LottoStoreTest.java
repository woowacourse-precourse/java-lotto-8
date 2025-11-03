package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoStore;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


public class LottoStoreTest {
    @Test
    void 금액만큼_로또_생성() {
        int purchaseAmount = 5000; // 5개
        LottoStore store = new LottoStore(purchaseAmount);
        List<Lotto> lottos = store.getLottos();

        assertThat(lottos).hasSize(5);
        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers()).hasSize(6);
        }
    }
}
