package lotto.domain;

import lotto.adapter.in.RandomNumberGenerator;
import lotto.application.LottoMachine;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    @Test
    void publishLotteries() {
        LottoMachine lottoMachine = new LottoMachine(new RandomNumberGenerator());
        assertThat(lottoMachine.publishLotteries(new PayAmount(3000))).hasSize(3);
    }
}