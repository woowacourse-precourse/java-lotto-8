package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMachineTest {
    @DisplayName("구입 금액에 해당하는 개수만큼 로또를 발행해야 한다.")
    @Test
    void 구입_금액에_해당하는_개수만큼_로또를_발행해야_한다() {
        int purchaseAmount = 8000;
        LottoMachine lottoMachine = new LottoMachine();

        List<Lotto> purchasedLottos = lottoMachine.purchaseLottos(purchaseAmount);

        assertThat(purchasedLottos).hasSize(8);
    }
}
