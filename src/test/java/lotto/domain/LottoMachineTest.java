package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    private LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        lottoMachine = new LottoMachine();
    }

    @DisplayName("구입 금액 8000원으로 8개의 로또를 발행한다.")
    @Test
    void issueLottosCountTest() {
        // given
        int purchaseAmount = 8000;

        // when
        Lottos issuedLottos = lottoMachine.issueLottos(purchaseAmount);

        // then
        assertThat(issuedLottos.getIssuedLottos()).hasSize(8);
    }

    @DisplayName("구입 금액 1000원으로 1개의 로또를 발행한다.")
    @Test
    void issueLottosSingleCountTest() {
        // given
        int purchaseAmount = 1000;

        // when
        Lottos issuedLottos = lottoMachine.issueLottos(purchaseAmount);

        // then
        assertThat(issuedLottos.getIssuedLottos()).hasSize(1);
    }

    @DisplayName("발행된 로또는 6개의 번호를 가지고 있다.")
    @Test
    void issuedLottosHaveSixNumbers() {
        // given
        int purchaseAmount = 1000;

        // when
        Lottos issuedLottos = lottoMachine.issueLottos(purchaseAmount);
        Lotto singleLotto = issuedLottos.getIssuedLottos().getFirst();

        // then
        assertThat(singleLotto.getNumbers()).hasSize(6);
    }
}