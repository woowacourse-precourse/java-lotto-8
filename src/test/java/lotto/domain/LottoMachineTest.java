package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoMachineTest {
    @DisplayName("1000원으로 로또 1장을 구매한다.")
    @Test
    void 천원으로_로또_1장을_구매한다() {
        LottoMachine lottoMachine = new LottoMachine();
        List<Lotto> lottos = lottoMachine.purchaseLottos(1000);

        assertThat(lottos).hasSize(1);
    }

    @DisplayName("8000원으로 로또 8장을 구매한다.")
    @Test
    void 팔천원으로_로또_8장을_구매한다() {
        LottoMachine lottoMachine = new LottoMachine();
        List<Lotto> lottos = lottoMachine.purchaseLottos(8000);

        assertThat(lottos).hasSize(8);
    }

    @DisplayName("1000원 단위가 아닌 금액으로 구매하면 예외가 발생한다.")
    @Test
    void 천원_단위가_아닌_금액으로_구매하면_예외가_발생한다() {
        LottoMachine lottoMachine = new LottoMachine();

        assertThatThrownBy(() -> lottoMachine.purchaseLottos(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("0원 이하 금액으로 구매하면 예외가 발생한다.")
    @Test
    void 영원_이하_금액으로_구매하면_예외가_발생한다() {
        LottoMachine lottoMachine = new LottoMachine();

        assertThatThrownBy(() -> lottoMachine.purchaseLottos(0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}