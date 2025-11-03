package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottosTest {

    @DisplayName("당첨 번호와 비교하여 전체 당첨 통계를 정확히 반환한다.")
    @Test
    void calculateResultTest() {
        // given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoResult result = getLottoResult(winningNumbers);
        Map<LottoRank, Integer> statistics = result.getStatistics();

        // then
        assertThat(statistics.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.MISS)).isEqualTo(2);
    }

    private static LottoResult getLottoResult(Lotto winningNumbers) {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lottos userLottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등 (3개 일치)
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4등 (4개 일치)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등 (5개 일치, 보너스X)
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등 (5개 일치 + 보너스)
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등 (6개 일치)
                new Lotto(List.of(10, 11, 12, 13, 14, 15)), // 꽝
                new Lotto(List.of(10, 11, 12, 13, 14, 15))  // 꽝
        ));

        // when
        LottoResult result = userLottos.calculateResult(winningLotto);
        return result;
    }
}