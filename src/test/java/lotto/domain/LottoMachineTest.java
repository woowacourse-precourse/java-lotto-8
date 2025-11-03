package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoMachineTest {

    @DisplayName("성공: 구입 금액 만큼 로또 발행")
    @Test
    void purchaseLottosTest() {
        LottoMachine lottoMachine = new LottoMachine();
        int money = 5000;
        List<Lotto> lottos = lottoMachine.purchaseLottos(money);

        assertThat(lottos).hasSize(5);
    }
}
