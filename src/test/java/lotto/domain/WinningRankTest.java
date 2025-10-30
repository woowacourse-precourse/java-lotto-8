package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import lotto.domain.winning.WinningRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningRankTest {

    @DisplayName("당첨 여부를 계산할 수 있다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("matchStatus")
    void 당첨_여부_계산(String title, Integer matchCount, Boolean hasBonusMatch, WinningRank expectedRank) {
        WinningRank winningRank = WinningRank.getWinningRank(matchCount, hasBonusMatch);

        assertThat(winningRank).isEqualTo(expectedRank);
    }

    private static Stream<Arguments> matchStatus() {
        return Stream.of(
                Arguments.of("1등: 6개", 6, false, WinningRank.FIRST),
                Arguments.of("2등: 5개 + 보너스 번호", 5, true, WinningRank.SECOND),
                Arguments.of("3등: 5개", 5, false, WinningRank.THIRD),
                Arguments.of("4등: 4개", 4, false, WinningRank.FORTH),
                Arguments.of("5등: 3개", 3, false, WinningRank.FIFTH),
                Arguments.of("꽝: 2개 이하", 2, false, WinningRank.NONE),
                Arguments.of("꽝: 2개 이하", 1, false, WinningRank.NONE),
                Arguments.of("꽝: 2개 이하", 0, false, WinningRank.NONE)
        );
    }
}
