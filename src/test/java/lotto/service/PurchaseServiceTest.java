package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.entity.Lotto;
import lotto.domain.vo.PurchasePrice;
import lotto.generator.NumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

class PurchaseServiceTest {

    static class FakeGenerator implements NumberGenerator {
        private final Deque<List<Integer>> queue = new ArrayDeque<>();
        FakeGenerator(List<List<Integer>> batches) {
            queue.addAll(batches);
        }
        @Override public List<Integer> generate() {
            return queue.removeFirst();
        }
    }

    @Test
    @DisplayName("구입 금액(8000원)에 해당하는 수량(8장)만큼 로또를 발행한다")
    void 구입금액만큼_발행() {
        // given
        List<List<Integer>> generatorLottos = List.of(
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
        FakeGenerator generator = new FakeGenerator(generatorLottos);
        PurchaseService service = new PurchaseService(generator);

        // when
        List<Lotto> lottos = service.purchase(new PurchasePrice(8000));

        // then
        assertThat(lottos).hasSize(8);
        assertThat(lottos.get(0).getNumbers()).containsExactly(8, 21, 23, 41, 42, 43);
        assertThat(lottos.get(1).getNumbers()).containsExactly(3, 5, 11, 16, 32, 38);
        assertThat(lottos.get(2).getNumbers()).containsExactly(7, 11, 16, 35, 36, 44);
        assertThat(lottos.get(3).getNumbers()).containsExactly(1, 8, 11, 31, 41, 42);
        assertThat(lottos.get(4).getNumbers()).containsExactly(13, 14, 16, 38, 42, 45);
        assertThat(lottos.get(5).getNumbers()).containsExactly(7, 11, 30, 40, 42, 43);
        assertThat(lottos.get(6).getNumbers()).containsExactly(2, 13, 22, 32, 38, 45);
        assertThat(lottos.get(7).getNumbers()).containsExactly(1, 3, 5, 14, 22, 45);
    }
}