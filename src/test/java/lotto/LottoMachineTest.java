package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMachineTest {
    private LottoMachine lottoMachine;

    @BeforeEach
    void setUp() {
        lottoMachine = new LottoMachine();
    }

    @Test
    @DisplayName("구입 금액에 해당하는 개수만큼 로또를 발행한다")
    void purchaseLottos_validAmount_returnsCorrectCount() {
        List<Lotto> lottos = lottoMachine.purchaseLottos(8000);
        assertThat(lottos).hasSize(8);
    }

    @Test
    @DisplayName("발행된 로또는 6개의 번호를 가진다")
    void purchaseLottos_generatedLotto_hasSixNumbers() {
        List<Lotto> lottos = lottoMachine.purchaseLottos(1000);
        assertThat(lottos.get(0).getNumbers()).hasSize(6);
    }

    @Test
    @DisplayName("발행된 로또의 번호는 오름차순으로 정렬되어 있다")
    void purchaseLottos_generatedLotto_isSorted() {
        List<Lotto> lottos = lottoMachine.purchaseLottos(1000);
        List<Integer> numbers = lottos.get(0).getNumbers();

        for (int i = 0; i < numbers.size() - 1; i++) {
            assertThat(numbers.get(i)).isLessThan(numbers.get(i + 1));
        }
    }

    @Test
    @DisplayName("발행된 로또의 번호는 1부터 45 사이이다")
    void purchaseLottos_generatedLotto_numbersInRange() {
        List<Lotto> lottos = lottoMachine.purchaseLottos(1000);
        List<Integer> numbers = lottos.get(0).getNumbers();

        for (int number : numbers) {
            assertThat(number).isBetween(1, 45);
        }
    }
}
