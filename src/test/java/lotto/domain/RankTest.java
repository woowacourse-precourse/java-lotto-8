package lotto.domain;

import java.util.stream.Stream;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RankTest {

    private static Stream<Arguments> findRankProvider() {
        return Stream.of(
                arguments(6, false, Rank.FIRST),
                arguments(5, true, Rank.SECOND),
                arguments(5, false, Rank.THIRD),
                arguments(4, true, Rank.FOURTH),
                arguments(4, false, Rank.FOURTH),
                arguments(3, true, Rank.FIFTH),
                arguments(3, false, Rank.FIFTH),
                arguments(2, true, Rank.MISS),
                arguments(2, false, Rank.MISS),
                arguments(1, true, Rank.MISS),
                arguments(1, false, Rank.MISS),
                arguments(0, true, Rank.MISS),
                arguments(0, false, Rank.MISS)
        );
    }

    @ParameterizedTest
    @MethodSource("findRankProvider")
    void 당첨번호와_일치한_개수와_보너스번호_일치여부를_통해_몇등인지_반환한다(int matchCount, boolean bonusMatched, Rank expectedRank) {
        // when
        Rank rank = Rank.findRank(matchCount, bonusMatched);

        // then
        assertThat(rank).isEqualTo(expectedRank);
    }

}