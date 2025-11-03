package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class RankTest {

    @Test
    void getPrize는_각_등수의_상금을_정확히_반환한다() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.getPrize()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.getPrize()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.getPrize()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000L);
        assertThat(Rank.NONE.getPrize()).isEqualTo(0L);
    }

    @ParameterizedTest()
    @CsvSource({
            // 1등
            "6, false, FIRST",
            "6, true, FIRST",
            // 2등
            "5, true, SECOND",
            // 3등
            "5, false, THIRD",
            // 4등
            "4, false, FOURTH",
            "4, true, FOURTH",
            // 5등
            "3, false, FIFTH",
            "3, true, FIFTH",
            // 당첨 없음
            "2, false, NONE",
            "2, true, NONE",
            "1, false, NONE",
            "1, true, NONE",
            "0, false, NONE",
            "0, true, NONE"
    })
    void from은_매치개수와_보너스여부에_따라_Rank를_반환한다(int matchCount, boolean bonusMatched, Rank expected) {
        assertThat(Rank.from(matchCount, bonusMatched)).isEqualTo(expected);
    }
}
