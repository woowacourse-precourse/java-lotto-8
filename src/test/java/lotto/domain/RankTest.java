package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RankTest {

    private static Stream<Arguments> rankMappingProvider() {
        return Stream.of(
                Arguments.of(6, false, Rank.FIRST),
                Arguments.of(5, true, Rank.SECOND),
                Arguments.of(5, false, Rank.THIRD),
                Arguments.of(4, false, Rank.FOURTH),
                Arguments.of(3, false, Rank.FIFTH),
                Arguments.of(2, false, Rank.NONE)
        );
    }

    @DisplayName("Rank_매핑이_정확히_된다")
    @ParameterizedTest(name = "{index} => match={0}, bonus={1} → {2}")
    @MethodSource("rankMappingProvider")
        // given
    void Rank_매핑이_정확히_된다(int matchCount, boolean bonus, Rank expected) {
        // when
        Rank actual = Rank.valueOf(matchCount, bonus);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("Rank의_상금이_정상적으로_반환된다")
    @Test
    void Rank_상금_확인() {
        // when & then
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000L);
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000L);
    }
}
