package lotto;

import lotto.Domain.Lotto;
import lotto.Service.LottoMachine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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
    @DisplayName("구입 금액에 따라 로또를 발행한다.")
    void purchase() {
        List<Lotto> lottos = lottoMachine.purchase(5000);
        assertThat(lottos).hasSize(5);
    }

    @Test
    @DisplayName("1,000원당 로또 1장을 발행한다.")
    void purchaseOneLottoPerThousand() {
        List<Lotto> lottos = lottoMachine.purchase(1000);
        assertThat(lottos).hasSize(1);
    }

    @Test
    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다.")
    void purchaseWithInvalidAmount() {
        assertThatThrownBy(() -> lottoMachine.purchase(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다.")
    void purchaseWithZeroOrNegative() {
        assertThatThrownBy(() -> lottoMachine.purchase(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
