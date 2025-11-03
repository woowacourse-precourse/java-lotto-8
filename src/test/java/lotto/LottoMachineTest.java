package lotto;


import lotto.model.Amount;
import lotto.model.LottoMachine;
import lotto.model.Lottos;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LottoMachineTest {

    @Test
    void 로또의_1개의_발행가격은_1000원이다() {
        //given
        Amount amount = new Amount(5000);

        //when
        LottoMachine lottoMachine = new LottoMachine(amount);

        //then
        assertThat(lottoMachine.getIssueCount()).isEqualTo(5);
    }

    @Test
    void 입력한_금액에_비례하여_로또를_생성한다() {
        //giver
        Amount amount = new Amount(5000);

        //when
        LottoMachine lottoMachine = new LottoMachine(amount);
        Lottos lottos = lottoMachine.getLottos();

        //then
        assertThat(lottos.getLottos().size()).isEqualTo(5);
    }
}
