package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.NumberGenerator;
import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGameServiceTest {

    @DisplayName("구입 금액, 당첨 번호, 보너스 번호, 생성기를 받아 전체 게임 결과를 계산한다")
    @Test
    void 전체_게임_흐름() {
        // given
        int amount = 4_000;
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        NumberGenerator generator = fake(
                List.of(1, 2, 3, 4, 5, 6),   // FIRST
                List.of(1, 2, 3, 4, 5, 7),   // SECOND
                List.of(1, 2, 3, 4, 9, 10),  // FOURTH
                List.of(8, 9, 10, 11, 12, 13) // NONE
        );

        // when
        LottoGameResult result = LottoGameService.play(amount, winning, bonus, generator);

        // then
        assertThat(result.tickets()).hasSize(4);

        Map<Rank, Integer> counts = result.counts();
        assertThat(counts.getOrDefault(Rank.FIRST, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.SECOND, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.THIRD, 0)).isEqualTo(0);
        assertThat(counts.getOrDefault(Rank.FOURTH, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.FIFTH, 0)).isEqualTo(0);
        assertThat(counts.getOrDefault(Rank.NONE, 0)).isEqualTo(1);

        // 총 상금: 2,000,000,000 + 30,000,000 + 50,000 = 2,030,050,000
        assertThat(result.totalPrize()).isEqualTo(2_030_050_000L);

        // 수익률: (2,030,050,000 / 4,000) * 100 = 50,751,250.0 %
        assertThat(result.yield()).isEqualTo(50_751_250.0);
    }

    private static NumberGenerator fake(List<Integer>... sequences) {
        Deque<List<Integer>> queue = new ArrayDeque<>(List.of(sequences));
        List<Integer> last = sequences[sequences.length - 1];
        return () -> {
            if (queue.isEmpty()) {
                return last;
            }
            return queue.removeFirst();
        };
    }
}
