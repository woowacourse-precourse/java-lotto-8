package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoMachineTest {

    @Test
    void 입력금액에_따라_로또_묶음이_발행된다(){
        LottoMachine machine = new LottoMachine();

        assertThat(machine.generateLottos(1000)).hasSize(1);
        assertThat(machine.generateLottos(5000)).hasSize(5);
    }

    @Test
    void 입력이_1000원_단위가_아니면_예외를_발생한다(){
        LottoMachine machine = new LottoMachine();

        assertThatThrownBy(() -> machine.generateLottos(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
