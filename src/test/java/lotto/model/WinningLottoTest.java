package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {
    @Test
    void 로또와_비교하여_1등_판정() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        Rank rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    void 로또와_비교하여_2등_판정() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Rank rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @Test
    void 로또와_비교하여_3등_판정() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        Rank rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @Test
    void 로또와_비교하여_미당첨_판정() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(8, 9, 10, 11, 12, 13));

        Rank rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.NONE);
    }
}
