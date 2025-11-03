package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoMachineTest {
    @DisplayName("입력 금액에 맞는 개수의 로또가 발행된다.")
    @Test
    void 금액에_맞는_로또수량_발행() {
        List<Lotto> lottos = LottoMachine.publishLottos(8000);
        assertThat(lottos).hasSize(8);
    }
}
