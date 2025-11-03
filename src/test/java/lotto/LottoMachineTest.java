package lotto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoMachineTest {

    private LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        lottoMachine = new LottoMachine();
    }

    @Test
    void PurchaseAmount_Test() {
        int money = 8000;

        List<Lotto> lottos = lottoMachine.purchaseLottos(money);
        assertThat(lottos.size()).isEqualTo(8);
    }

    @Test
    void InvalidPurchaseAmount_Test() {
        int money = 1500;

        assertThatThrownBy(() -> lottoMachine.purchaseLottos(money))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @Test
    void ZeroPurchaseAmount_Test() {
        int money = 0;

        assertThatThrownBy(() -> lottoMachine.purchaseLottos(money))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @Test
    void CreatedLottos_Validation_Test() {
        int money = 1000;

        List<Lotto> lottos = lottoMachine.purchaseLottos(money);

        assertThat(lottos.size()).isEqualTo(1);

        Lotto lotto = lottos.get(0);
        assertThat(lotto.getNumbers().size()).isEqualTo(6);

        List<Integer> numbers = lotto.getNumbers();
        assertThat(numbers).isSorted();
    }
}