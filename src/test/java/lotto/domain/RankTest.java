package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankTest {

    @Test
    @DisplayName("6개 일치면 1등")
    void firstPrize() {
        Lotto ticket = new Lotto(Arrays.asList(1,2,3,4,5,6));
        Set<Integer> main = new HashSet<>(Arrays.asList(1,2,3,4,5,6));
        WinningNumbers winning = new WinningNumbers(List.copyOf(main), 7);

        assertThat(winning.rankOf(ticket)).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("5개 + 보너스 일치면 2등")
    void secondPrize() {
        Lotto ticket = new Lotto(Arrays.asList(1,2,3,4,5,7));
        WinningNumbers winning = new WinningNumbers(Arrays.asList(1,2,3,4,5,6), 7);

        assertThat(winning.rankOf(ticket)).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("5개 일치(보너스 불일치)면 3등")
    void thirdPrize() {
        Lotto ticket = new Lotto(Arrays.asList(1,2,3,4,5,8));
        WinningNumbers winning = new WinningNumbers(Arrays.asList(1,2,3,4,5,6), 7);

        assertThat(winning.rankOf(ticket)).isEqualTo(Rank.THIRD);
    }

    @Test
    @DisplayName("4개 일치면 4등, 3개 일치면 5등")
    void fourthAndFifth() {
        WinningNumbers winning = new WinningNumbers(Arrays.asList(1,2,3,4,5,6), 7);

        assertThat(winning.rankOf(new Lotto(Arrays.asList(1,2,3,4,40,41)))).isEqualTo(Rank.FOURTH);
        assertThat(winning.rankOf(new Lotto(Arrays.asList(1,2,3,40,41,42)))).isEqualTo(Rank.FIFTH);
    }
}
