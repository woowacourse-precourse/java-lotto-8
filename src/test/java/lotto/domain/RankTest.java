package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH"
    })
    void 랭크_검색_성공(int matchCount, boolean matchBonus, Rank expected) {
        Optional<Rank> result = Rank.find(matchCount, matchBonus);
        assertThat(result).contains(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "2, false",
            "2, true",
            "1, false",
            "1, true",
            "0, false",
            "0, true"
    })
    void 랭크_검색_실패(int matchCount, boolean matchBonus) {
        Optional<Rank> result = Rank.find(matchCount, matchBonus);
        assertThat(result).isEmpty();
    }
}