package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import lotto.application.LottoMachine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoMachineTest {

    @Test
    @DisplayName("입력받은 금액 만큼 로또를 생성한다.")
    void inputValidAmount() {
        // given
        long amount = 5000L;

        // when
        List<Lotto> lottos = LottoMachine.createLottosByInputAmount(amount);

        // then
        assertThat(lottos.size()).isEqualTo(5);
    }
}
