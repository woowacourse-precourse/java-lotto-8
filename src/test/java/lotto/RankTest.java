package lotto;

import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class RankTest {
    @DisplayName("일치 개수와 보너스 여부로 등수를 반환한다.")
    @ParameterizedTest(name = "{0}개 일치, 보너스 {1} -> {2}")
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, true, FOURTH",
            "4, false, FOURTH",
            "3, true, FIFTH",
            "3, false, FIFTH",
            "2, true, NONE",
            "0, false, NONE"
    })
    void 로또_당첨번호_일치갯수에_따라_등수를_반환한다(int matchCount, boolean hasBonus, Rank expectedRank) {
        assertThat(Rank.valueOf(matchCount, hasBonus)).isEqualTo(expectedRank);
    }
}
