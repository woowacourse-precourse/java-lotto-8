package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {
    private static final Integer BONUS_NUMBER = 10;
    
    @DisplayName("당첨 결과에 대한 등수별 개수 집계")
    @Test
    void 당첨_등수별_개수_집계() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        Lottos lottos = getLottos();
        Map<WinningRank, Long> winningResult = lottos.getWinningResult(winningNumbers, BONUS_NUMBER);

        assertThat(winningResult)
                .hasSize(6)
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        WinningRank.FIRST, 1L,
                        WinningRank.SECOND, 1L,
                        WinningRank.THIRD, 2L, // 3등은 2개
                        WinningRank.FORTH, 1L,
                        WinningRank.FIFTH, 1L,
                        WinningRank.NONE, 1L
                ));
    }

    private Lottos getLottos() {
        List<List<Integer>> generatedNumbers = List.of(
                List.of(1, 2, 3, 4, 5, 6),              // 1등
                List.of(1, 2, 3, 4, 5, BONUS_NUMBER),   // 2등
                List.of(1, 2, 3, 4, 5, 11),             // 3등
                List.of(1, 2, 3, 4, 5, 11),             // 3등 (2개)
                List.of(1, 2, 3, 4, 11, 12),            // 4등
                List.of(1, 2, 3, 11, 12, 13),           // 5등
                List.of(11, 12, 13, 14, 15, 16)         // 꽝
        );

        NumberPicker mockNumberPicker = createMockNumberPicker(generatedNumbers);
        return new Lottos(generatedNumbers.size(), mockNumberPicker);
    }

    private NumberPicker createMockNumberPicker(List<List<Integer>> generatedNumbers) {
        AtomicInteger index = new AtomicInteger(0);
        return (start, end, count) -> generatedNumbers.get(index.getAndIncrement());
    }
}
