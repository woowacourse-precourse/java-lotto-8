package lotto.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class RankTest {

    static Stream<Arguments> winningRankProvider() {
        return Stream.of(
                Arguments.of(3, false, Rank.FIFTH),
                Arguments.of(4, false, Rank.FOURTH),
                Arguments.of(5, false, Rank.THIRD),
                Arguments.of(5, true, Rank.SECOND),
                Arguments.of(6, false, Rank.FIRST)
        );
    }

    @DisplayName("추첨 결과를 받아 당첨 결과 계산하기")
    @ParameterizedTest
    @MethodSource("winningRankProvider")
    void 추첨_결과를_받아_당첨_결과_계산하기(int winningRank, boolean isBonusNumberMatched, Rank expected) {
        Rank rank = Rank.of(winningRank, isBonusNumberMatched);

        assertEquals(expected, rank);
    }
}
