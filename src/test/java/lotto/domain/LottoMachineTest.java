package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LottoMachineTest {

    @Test
    void 로또_기계_객체_생성() {
        // given
        final Money money = new Money(3000);

        // when
        final LottoMachine lottoMachine = new LottoMachine(money);

        // then
        assertThat(lottoMachine.getMoney()).isEqualTo(3000);
        assertThat(lottoMachine.getLottos()).hasSize(3);
    }

    @Test
    void 로또_발행_갯수_확인() {
        // given
        final Money money = new Money(3000);
        final LottoMachine lottoMachine = new LottoMachine(money);

        // when
        final Integer lottoTicket = lottoMachine.countLottoTicket();

        // then
        assertThat(lottoTicket).isEqualTo(3);
    }

    @Test
    void 로또_출력() {
        // given
        final Money money = new Money(3000);
        final LottoMachine lottoMachine = new LottoMachine(money);

        // when & then
        lottoMachine.printLottoTicket();
    }
}