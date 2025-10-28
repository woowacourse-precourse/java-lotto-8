package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    @Test
    void 로또_결과_객체_생성() {
        // given
        final Money money = new Money(3000);
        final LottoMachine lottoMachine = new LottoMachine(money);

        final Lotto winningNumber = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        final LottoNumber bonusNumber = new LottoNumber(7);
        final WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        // when
        final LottoResult lottoResult = new LottoResult(lottoMachine, winningLotto);

        // then
        assertThat(lottoResult.getLottoMachine()).isEqualTo(lottoMachine);
        assertThat(lottoResult.getWinningLotto()).isEqualTo(winningLotto);
    }

    @Test
    void 로또_결과_출력() {
        // given
        final Money money = new Money(3000);
        final LottoMachine lottoMachine = new LottoMachine(money);

        final Lotto winningNumber = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        final LottoNumber bonusNumber = new LottoNumber(7);
        final WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        final LottoResult lottoResult = new LottoResult(lottoMachine, winningLotto);

        // when
        lottoResult.printStatics();
    }
}