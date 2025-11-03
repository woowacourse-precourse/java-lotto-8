package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMachineTest {

    @DisplayName("구입 금액으로 로또를 발행한다.")
    @Test
    void 구입_금액으로_로또를_발행한다() {
        PurchaseAmount amount = PurchaseAmount.from("3000");
        LottoMachine machine = new LottoMachine();
        
        List<Lotto> lottos = machine.generate(amount);
        
        assertThat(lottos).hasSize(3);
    }

    @DisplayName("발행된 로또는 각각 6개의 번호를 가진다.")
    @Test
    void 발행된_로또는_각각_6개의_번호를_가진다() {
        PurchaseAmount amount = PurchaseAmount.from("2000");
        LottoMachine machine = new LottoMachine();
        
        List<Lotto> lottos = machine.generate(amount);
        
        for (Lotto lotto : lottos) {
            assertThat(lotto.getNumbers()).hasSize(6);
        }
    }

    @DisplayName("발행된 로또 번호는 1부터 45 사이의 숫자이다.")
    @Test
    void 발행된_로또_번호는_1부터_45_사이의_숫자이다() {
        PurchaseAmount amount = PurchaseAmount.from("1000");
        LottoMachine machine = new LottoMachine();
        
        List<Lotto> lottos = machine.generate(amount);
        
        for (Lotto lotto : lottos) {
            for (Integer number : lotto.getNumbers()) {
                assertThat(number).isBetween(1, 45);
            }
        }
    }
}

