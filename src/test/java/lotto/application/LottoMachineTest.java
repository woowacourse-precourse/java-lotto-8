package lotto.application;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoMachineTest {

    static class StubNumberGenerator implements NumberGenerator {
        private final List<Integer> numbersToReturn;
        private int calls;

        StubNumberGenerator(List<Integer> numbersToReturn) {
            this.numbersToReturn = numbersToReturn;
        }

        @Override
        public List<Integer> generate() {
            calls++;
            return numbersToReturn;
        }

        int calls() {
            return calls;
        }
    }

    @Test
    @DisplayName("구입 금액 / 1000 만큼 로또를 발행한다")
    void generateByPurchaseAmount() {
        StubNumberGenerator gen = new StubNumberGenerator(List.of(45, 1, 10, 3, 7, 30));
        List<Lotto> lottos = LottoMachine.generate(8000, gen);

        assertThat(lottos).hasSize(8);
        assertThat(gen.calls()).isEqualTo(8);

        // 발행된 각 로또는 오름차순 보관(= Lotto 내부 정렬 규칙)
        for (Lotto l : lottos) {
            assertThat(l.getNumbers()).containsExactly(1, 3, 7, 10, 30, 45);
        }
    }

    @Test
    @DisplayName("구입 금액은 1,000원 단위의 양수여야 한다")
    void validatePurchaseAmount() {
        StubNumberGenerator gen = new StubNumberGenerator(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> LottoMachine.generate(0, gen))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> LottoMachine.generate(-1000, gen))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> LottoMachine.generate(8500, gen))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("최소 금액 1,000원은 1장을 발행한다")
    void oneTicketForMinAmount() {
        StubNumberGenerator gen = new StubNumberGenerator(List.of(1, 2, 3, 4, 5, 6));
        List<Lotto> lottos = LottoMachine.generate(1000, gen);

        assertThat(lottos).hasSize(1);
        assertThat(gen.calls()).isEqualTo(1);
    }
}
