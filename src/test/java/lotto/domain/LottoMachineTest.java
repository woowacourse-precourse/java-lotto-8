package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    @Test
    void publishLotteries() {
        LottoMachine lottoMachine = new LottoMachine();
        assertThat(lottoMachine.publishLotteries(new PayAmount(3000))).hasSize(3);
    }
}