package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RankTest {

    @DisplayName("순위 1등이 바르게 나오는지 테스트")
    @Test
    void isCorrectRankSix() {
        //given
        int count = 6;
        boolean bonus = false;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(Rank.MATCH_SIX);
    }

    @DisplayName("순위 2등이 바르게 나오는지 테스트")
    @Test
    void isCorrectRankFiveAndBonus() {
        //given
        int count = 5;
        boolean bonus = true;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(Rank.MATCH_FIVE_AND_BONUS);
    }

    @DisplayName("순위 3등이 바르게 나오는지 테스트")
    @Test
    void isCorrectRankFive() {
        //given
        int count = 5;
        boolean bonus = false;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(Rank.MATCH_FIVE);
    }

    @DisplayName("순위 4등이 바르게 나오는지 테스트")
    @Test
    void isCorrectRankFour() {
        //given
        int count = 4;
        boolean bonus = false;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(Rank.MATCH_FOUR);
    }

    @DisplayName("순위 3등이 바르게 나오는지 테스트")
    @Test
    void isCorrectRankThree() {
        //given
        int count = 3;
        boolean bonus = false;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(Rank.MATCH_THREE);
    }

    @DisplayName("순위 3등에 보너스가 일치할 경우 바르게 나오는지 테스트")
    @Test
    void isCorrectRankThreeAndBonus() {
        //given
        int count = 3;
        boolean bonus = true;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(Rank.MATCH_THREE);
    }

    @DisplayName("순위에 없을 경우 null 반환하는지 테스트")
    @Test
    void isCorrectReturnNull() {
        //given
        int count = 1;
        boolean bonus = true;

        //when
        Rank rank = Rank.findRank(count, bonus);

        //then
        assertThat(rank).isEqualTo(null);
    }
}
