package lotto.model;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class WinningLottoTest {

    @Test
    void 일치개수에_따라_등수가_결정된다() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        assertThat(winning.getRank(Lotto.from(List.of(1, 2, 3, 4, 5, 6)))).isEqualTo(Rank.FIRST);
        assertThat(winning.getRank(Lotto.from(List.of(1, 2, 3, 4, 5, 7)))).isEqualTo(Rank.SECOND);
        assertThat(winning.getRank(Lotto.from(List.of(1, 2, 3, 4, 5, 45)))).isEqualTo(Rank.THIRD);
        assertThat(winning.getRank(Lotto.from(List.of(1, 2, 3, 4, 40, 41)))).isEqualTo(Rank.FOURTH);
        assertThat(winning.getRank(Lotto.from(List.of(1, 2, 3, 33, 40, 41)))).isEqualTo(Rank.FIFTH);
        assertThat(winning.getRank(Lotto.from(List.of(1, 2, 20, 21, 22, 23)))).isEqualTo(Rank.NONE);
    }
}
