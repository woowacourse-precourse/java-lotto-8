package service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WinningRankTest {


    @Test
    @DisplayName("matchCount와 bonus 값에 맞는 WinningRank(ENUM)이 반환되어야 한다.")
    void matchCount와_bonus_값에_맞는_WinningRank이_반환되어야한다() {

        //given
        int matchCount = 3;
        boolean bonus = false;

        //when & then
        WinningRank winningRank = WinningRank.findWinningRank(3, false);
        Assertions.assertThat(winningRank.name()).isEqualTo("THREE_MATCH");
    }

}