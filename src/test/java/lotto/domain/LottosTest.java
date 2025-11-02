package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {

    @Test
    void lottos_CreateSuccess() {
        Lottos lottos = new Lottos(List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12)), new Lotto(List.of(45, 44, 43, 42, 41, 40))));
    }

    @Test
    void checkResults() {
        Lottos lottos = new Lottos(List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), new Lotto(List.of(45, 44, 43, 42, 41, 40))));
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Map<Rank, Integer> rankResult = lottos.checkResults(winningLotto);

        assertThat(rankResult.get(Rank.FIRST)).isEqualTo(1);
        assertThat(rankResult.get(Rank.SECOND)).isEqualTo(1);
        assertThat(rankResult.get(Rank.THIRD)).isEqualTo(0);
        assertThat(rankResult.get(Rank.FOURTH)).isEqualTo(0);
        assertThat(rankResult.get(Rank.MISS)).isEqualTo(1);
    }
}
