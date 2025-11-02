package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoMachineTest {
    @DisplayName("구입 금액으로 로또 개수를 계산한다.")
    @Test
    void 로또_개수_계산() {
        LottoMachine machine = new LottoMachine();
        int count = machine.calculateLottoCount(5000);

        assertThat(count).isEqualTo(5);
    }

    @DisplayName("1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 금액_단위_검증() {
        LottoMachine machine = new LottoMachine();

        assertThatThrownBy(() -> machine.calculateLottoCount(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("1000원 미만이면 예외가 발생한다.")
    @Test
    void 최소_금액_검증() {
        LottoMachine machine = new LottoMachine();

        assertThatThrownBy(() -> machine.calculateLottoCount(500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("지정된 개수만큼 로또를 발행한다.")
    @Test
    void 로또_발행() {
        LottoMachine machine = new LottoMachine();
        int count = 5;

        assertThat(machine.issueLottos(count)).hasSize(count);
    }
}