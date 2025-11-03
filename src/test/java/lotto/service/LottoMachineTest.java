package lotto.service;

import lotto.Lotto;
import lotto.support.FakeNumberGenerator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    @Test
    void 구매금액은_1000원_단위여야_한다() {
        LottoMachine m = new LottoMachine(new FakeNumberGenerator(List.of(1,2,3,4,5,6)));
        assertThatThrownBy(() -> m.countByAmount(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> m.countByAmount(1500)).isInstanceOf(IllegalArgumentException.class);
        assertThat(m.countByAmount(8000)).isEqualTo(8);
    }

    @Test
    void 지정된_개수만큼_로또를_발행한다() {
        LottoMachine m = new LottoMachine(new FakeNumberGenerator(List.of(6,5,4,3,2,1)));
        List<Lotto> lottos = m.issue(2000);
        assertThat(lottos).hasSize(2);
        assertThat(lottos.get(0).numbers()).containsExactly(1,2,3,4,5,6);
        assertThat(lottos.get(1).numbers()).containsExactly(1,2,3,4,5,6);
    }
}
