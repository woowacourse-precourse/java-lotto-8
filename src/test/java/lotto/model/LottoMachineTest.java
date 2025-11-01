package lotto.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class LottoMachineTest {

    @Test
    void publishLotteries() {
        LottoMachine lottoMachine = new LottoMachine();
        assertThat(lottoMachine.publishLotteries(new PayAmount(3000))).hasSize(3);
    }
}