package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottosTest {
    @Test
    @DisplayName("Lottos 생성 및 추가 테스트")
    void createLottos() {
        Lottos lottos = Lottos.of(new ArrayList<>());
        Lotto lotto = Lotto.of(List.of(1, 2, 3, 4, 5, 6));
        lottos.add(lotto);

        assertThat(lottos).isEqualTo(lottos);
    }

    @Test
    @DisplayName("로또 비교 테스트")
    void matchAll() {
        WinningLotto winningLotto = WinningLotto.of(
                Lotto.of(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        Lottos lottos = Lottos.of(List.of(
                Lotto.of(List.of(1, 2, 3, 4, 5, 6)),
                Lotto.of(List.of(1, 2, 3, 4, 5, 7)),
                Lotto.of(List.of(1, 2, 3, 4, 8, 9))
        ));

        LottoResult result = lottos.matchAll(winningLotto);
        Map<Rank, Integer> expectedCounts = new EnumMap<>(Rank.class);
        expectedCounts.put(Rank.FIRST, 1);
        expectedCounts.put(Rank.SECOND, 1);
        expectedCounts.put(Rank.THIRD, 0);
        expectedCounts.put(Rank.FOURTH, 1);
        expectedCounts.put(Rank.FIFTH, 0);
        expectedCounts.put(Rank.MISS, 0);

        for (Rank rank : Rank.values()) {
            assertThat(result.getCount(rank)).isEqualTo(expectedCounts.get(rank));
        }
    }
}
