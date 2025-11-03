package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class LottoMachineTest {

    @DisplayName("로또 1장을 생성하면 6개의 번호가 중복 없이 생성됨")
    @Test
    void 로또_번호_6개_생성_검증() {
        LottoMachine machine = new LottoMachine();

        List<Lotto> lottos = machine.generateLottos(1);

        assertThat(lottos).hasSize(1);
        List<Integer> numbers = lottos.get(0).getNumbers();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
        assertThat(numbers).allMatch(num -> num >= 1 && num <= 45);
        assertThat(numbers).isSorted();
    }

    @DisplayName("구입 개수만큼 로또가 생성됨")
    @Test
    void 로또_여러장_생성_검증() {
        LottoMachine machine = new LottoMachine();

        List<Lotto> lottos = machine.generateLottos(5);

        assertThat(lottos).hasSize(5);
    }

    @DisplayName("0 이하의 로또 개수를 요청하면 예외 발생함")
    @Test
    void 로또_개수_음수_예외() {
        LottoMachine machine = new LottoMachine();

        assertThatThrownBy(() -> machine.generateLottos(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
