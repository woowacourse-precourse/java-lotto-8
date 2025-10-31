package service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class WinningRankTest {

    @ParameterizedTest
    @DisplayName("matchCount와 bonus 값에 맞는 WinningRank(ENUM)이 반환되어야 한다.")
    @CsvSource(value = {"3,false,THREE_MATCH", "5,false, FIVE_MATCH", "5, true, FIVE_BONUS_MATCH"})
    void matchCount와_bonus_값에_맞는_WinningRank이_반환되어야한다(int matchCount, boolean bonus, String expected) {

        WinningRank winningRank = WinningRank.findWinningRank(matchCount, bonus);
        Assertions.assertThat(winningRank.name()).isEqualTo(expected);
    }

}