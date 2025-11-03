package lotto;

import lotto.Dto.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Rank Enum 테스트")
class RankTest {

    @DisplayName("일치 개수와 보너스 여부에 따라 정확한 등수를 반환한다.")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH",
            "2, false, NONE",
            "1, false, NONE",
            "0, false, NONE"
    })
    void valueOfTest(int matchCount, boolean bonusMatch, Rank expectedRank) {
        // when
        Rank result = Rank.valueOf(matchCount, bonusMatch);

        // then
        assertThat(result).isEqualTo(expectedRank);
    }
}
