package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    private static Stream<Arguments> provideRankTestCases() {
        return Stream.of(
                Arguments.of("6개 번호 일치하면 true를 반환한다",
                        Rank.FIRST, 6, false, true),
                Arguments.of("5개 맞고 보너스 번호 맞으면 true를 반환한다",
                        Rank.SECOND, 5, true, true),
                Arguments.of("5개 맞고 보너스 번호 안맞으면 true를 반환한다",
                        Rank.THIRD, 5, false, true),
                Arguments.of("4개 번호 일치하면 true를 반환한다",
                        Rank.FOURTH, 4, false, true),
                Arguments.of("3개 번호 일치하면 true를 반환한다",
                        Rank.FIFTH, 3, false, true),
                Arguments.of("2개 번호 일치하면 true를 반환한다",
                        Rank.NONE, 2, false, true),
                Arguments.of("1개 번호 일치하면 true를 반환한다",
                        Rank.NONE, 1, false, true)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("provideRankTestCases")
    @DisplayName("랭크 matches")
    void success_rankMatchesTest(String description, Rank rank, int matchings, boolean isMatchingBonusNumber, boolean expected) {
        // given
        // when
        boolean matches = rank.matches(matchings, isMatchingBonusNumber);
        // then
        assertThat(matches).isEqualTo(expected);
    }
}