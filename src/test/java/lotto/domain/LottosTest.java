package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {

    private Lottos lottos;
    private WinningNumbers winningNumbers;

    @BeforeEach
    void setUp() {
        // given
        lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)), // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10)) // 5등
        ));
        winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    }

    @DisplayName("로또_묶음의_개수가_정상적으로_저장된다")
    @Test
    void 로또_묶음의_개수가_정상적으로_저장된다() {
        // when
        int size = lottos.size();

        // then
        assertThat(size).isEqualTo(4);
    }

    @DisplayName("전체_로또의_당첨_결과를_분석하여_등수별_개수를_반환한다")
    @Test
    void 전체_로또의_당첨_결과를_분석하여_등수별_개수를_반환한다() {
        // when
        Map<Rank, Integer> result = lottos.calculateWinningStatistics(winningNumbers);

        // then
        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }
}
