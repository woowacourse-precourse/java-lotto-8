package lotto;

import lotto.model.WinningRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class WinningRankTest {

    @DisplayName("일치하는 숫자 개수와 보너스 일치 여부에 따라 당첨 등수를 반환한다")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND", 
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH"
    })
    void 당첨_등수를_반환한다(int matchCount, boolean bonusMatch, String expectedRank) {
        WinningRank rank = WinningRank.valueOf(matchCount, bonusMatch);
        
        assertThat(rank.name()).isEqualTo(expectedRank);
    }
    
    @DisplayName("2개 이하로 일치하면 당첨되지 않는다")
    @ParameterizedTest
    @CsvSource({
            "2, false",
            "1, false", 
            "0, false",
            "2, true",
            "1, true",
            "0, true"
    })
    void 당첨되지_않는다(int matchCount, boolean bonusMatch) {
        WinningRank rank = WinningRank.valueOf(matchCount, bonusMatch);
        
        assertThat(rank).isEqualTo(WinningRank.NONE);
    }
    
    @Test
    @DisplayName("1등 당첨금은 2,000,000,000원이다")
    void 일등_당첨금을_반환한다() {
        assertThat(WinningRank.FIRST.getPrize()).isEqualTo(2_000_000_000);
    }
    
    @Test
    @DisplayName("당첨되지 않으면 당첨금은 0원이다")
    void 당첨되지_않으면_당첨금은_0원이다() {
        assertThat(WinningRank.NONE.getPrize()).isEqualTo(0);
    }
}