package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class RankTest {

    @DisplayName("성공: 당첨결과가 정확함")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "4, true, FOURTH",
            "3, false, FIFTH",
            "3, true, FIFTH",
            "2, false, MISS",
            "1, true, MISS",
            "0, false, MISS"
    })
    void valueOfTest(int matchCount, boolean hasBonus, Rank expectedRank) {
        Rank rank =  Rank.valueOf(matchCount, hasBonus);
        assertThat(rank).isEqualTo(expectedRank);
    }
}
