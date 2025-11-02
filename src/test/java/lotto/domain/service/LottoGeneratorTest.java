package lotto.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.port.random.NumberPickerPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoGeneratorTest {

    /** 간단한 Fake: 미리 넣어둔 시퀀스를 차례대로 반환 */
    static class FakeNumberPicker implements NumberPickerPort {
        private final Deque<List<Integer>> queue = new ArrayDeque<>();

        FakeNumberPicker push(List<Integer> six) {
            queue.addLast(six);
            return this;
        }

        @Override
        public List<Integer> pickSix() {
            if (queue.isEmpty()) {
                throw new IllegalStateException("no more sequences");
            }
            return queue.removeFirst();
        }
    }

    @Nested
    @DisplayName("장수만큼 로또 발행")
    class GenerateCount {

        @Test
        @DisplayName("요청한 장수만큼 발행되고 각 티켓은 6개 번호를 가진다")
        void generate_n_tickets_each_has_six_numbers() {
            FakeNumberPicker picker = new FakeNumberPicker()
                    .push(List.of(8, 21, 23, 41, 42, 43))
                    .push(List.of(3, 5, 11, 16, 32, 38))
                    .push(List.of(7, 11, 16, 35, 36, 44));

            LottoGenerator gen = new LottoGenerator(picker);

            Lottos lottos = gen.generate(3);

            assertThat(lottos.count()).isEqualTo(3);
            for (Lotto t : lottos.view()) {
                assertThat(t.numbersView()).hasSize(6);
            }
        }

        @Test
        @DisplayName("0 이하 장수 요청은 예외")
        void non_positive_count_throws() {
            LottoGenerator gen = new LottoGenerator(new FakeNumberPicker());
            assertThatThrownBy(() -> gen.generate(0))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> gen.generate(-1))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Test
    @DisplayName("생성된 각 로또는 오름차순 정렬이 보장된다(도메인 정렬/검증 통과)")
    void numbers_are_sorted_in_ticket() {
        FakeNumberPicker picker = new FakeNumberPicker()
                .push(List.of(43, 23, 21, 8, 42, 41)); // 뒤섞여 들어와도
        LottoGenerator gen = new LottoGenerator(picker);

        Lottos lottos = gen.generate(1);

        assertThat(lottos.view().getFirst().numbersView())
                .containsExactly(8, 21, 23, 41, 42, 43);
    }
}
