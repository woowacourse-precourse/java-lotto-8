package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottosTest {

    private Lotto lotto1; // 5등 (3개 일치)
    private Lotto lotto2; // 3등 (5개 일치)
    private Lotto lotto3; // 낙첨 (2개 일치)
    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        // given
        // 내 로또들
        lotto1 = new Lotto(List.of(1, 2, 3, 10, 11, 12)); // 3개 일치 (5등)
        lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 13)); // 5개 일치 (3등)
        lotto3 = new Lotto(List.of(1, 2, 10, 11, 12, 13)); // 2개 일치 (낙첨)

        // 당첨 번호
        winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등 번호
                7  // 보너스 번호
        );
    }

    @DisplayName("구매한 로또 묶음(Lottos)이 당첨 통계(Statistics)를 올바르게 생성한다.")
    @Test
    void 수익률_계산_테스트() {
        // given
        Lottos myLottos = new Lottos(List.of(lotto1, lotto2, lotto3));

        // when
        Statistics statistics = myLottos.calculateStatistics(winningLotto);
        Map<Rank, Integer> results = statistics.getResults();

        // then
        assertThat(results.get(Rank.FIRST)).isEqualTo(0);
        assertThat(results.get(Rank.SECOND)).isEqualTo(0);
        assertThat(results.get(Rank.THIRD)).isEqualTo(1); // lotto2 (1개)
        assertThat(results.get(Rank.FOURTH)).isEqualTo(0);
        assertThat(results.get(Rank.FIFTH)).isEqualTo(1); // lotto1 (1개)
        assertThat(results.containsKey(Rank.MISS)).isFalse();
    }
}