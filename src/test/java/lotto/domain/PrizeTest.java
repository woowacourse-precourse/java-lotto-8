package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PrizeTest {

    @Test
    @DisplayName("6개 일치시 1등 반환")
    void returnFirstPrizeWhen6Match() throws Exception{
        assertThat(Prize.valueOf(6, false)).isEqualTo(Prize.FIRST);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 일치 시 2등 반환")
    void returnSecondPrizeWhen5MatchAndBonus() throws Exception{
        assertThat(Prize.valueOf(5, true)).isEqualTo(Prize.SECOND);
    }

    @Test
    @DisplayName("5개 일치시 3등 반환")
    void returnThirdPrizeWhen5Match() throws Exception{
        assertThat(Prize.valueOf(5, false)).isEqualTo(Prize.THIRD);
    }

    @Test
    @DisplayName("4개 일치시 4등 반환")
    void returnFourthPrizeWhen4Match() throws Exception{
        assertThat(Prize.valueOf(4, false)).isEqualTo(Prize.FOURTH);
    }

    @Test
    @DisplayName("3개 일치시 5등 반환")
    void returnFifthPrizeWhen3Match() throws Exception{
        assertThat(Prize.valueOf(3, false)).isEqualTo(Prize.FIFTH);
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 1, 0})
    @DisplayName("이 외에는 NONE 반환")
    void returnNonePrizeWhenOthers(int matchCount) throws Exception{
        assertThat(Prize.valueOf(matchCount, false)).isEqualTo(Prize.NONE);
    }
}