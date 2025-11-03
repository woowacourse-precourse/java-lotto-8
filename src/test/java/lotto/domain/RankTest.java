package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RankTest {

    static Stream<Arguments> rankMatchCases() {
        return Stream.of(
                Arguments.of(6, 0, Rank.FIRST),
                Arguments.of(5, 1, Rank.SECOND),
                Arguments.of(5, 0, Rank.THIRD),
                Arguments.of(4, 0, Rank.FOURTH),
                Arguments.of(4, 0, Rank.FOURTH),
                Arguments.of(3, 0, Rank.FIFTH),
                Arguments.of(2, 0, Rank.NONE),
                Arguments.of(1, 0, Rank.NONE),
                Arguments.of(0, 0, Rank.NONE)
        );
    }

    static Stream<Arguments> rankRewardCases() {
        return Stream.of(
                Arguments.of(Rank.FIRST, 2_000_000_000),
                Arguments.of(Rank.SECOND, 30_000_000),
                Arguments.of(Rank.THIRD, 1_500_000),
                Arguments.of(Rank.FOURTH, 50_000),
                Arguments.of(Rank.FIFTH, 5_000),
                Arguments.of(Rank.NONE, 0)
        );
    }

    static Stream<Arguments> rankBonusRequirementCases() {
        return Stream.of(
                Arguments.of(Rank.FIRST, false),
                Arguments.of(Rank.SECOND, true),
                Arguments.of(Rank.THIRD, false)
        );
    }

    @ParameterizedTest
    @MethodSource("rankMatchCases")
    @DisplayName("일치 개수와 보너스 일치 여부에 따라 등수를 반환한다")
    void 일치_개수와_보너스_일치_여부에_따라_등수를_반환한다(int matchCount, int bonusCount, Rank expected) {
        Rank rank = Rank.of(matchCount, bonusCount);

        assertThat(rank).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("rankRewardCases")
    @DisplayName("등수별 상금을 반환한다")
    void 등수별_상금을_반환한다(Rank rank, int expectedReward) {
        int reward = rank.getReward();

        assertThat(reward).isEqualTo(expectedReward);
    }

    @ParameterizedTest
    @MethodSource("rankBonusRequirementCases")
    @DisplayName("등수별 보너스 번호 필요 여부를 반환한다")
    void 등수별_보너스_번호_필요_여부를_반환한다(Rank rank, boolean expected) {
        boolean requireBonus = rank.isRequireBonus();

        assertThat(requireBonus).isEqualTo(expected);
    }
}
