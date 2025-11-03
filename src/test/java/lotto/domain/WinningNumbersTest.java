package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningNumbersTest {

    private WinningNumbers winningNumbers;

    @BeforeEach
    void setUp() {
        // given
        winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    }

    @DisplayName("유효한_당첨_번호와_보너스_번호로_생성_가능하다")
    @Test
    void 유효한_당첨_번호와_보너스_번호로_생성_가능하다() {
        // given
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        // when & then
        assertThatCode(() -> new WinningNumbers(validNumbers, bonus))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또와_당첨_번호를_비교하여_일치_개수를_계산한다")
    @Test
    void 로또와_당첨_번호를_비교하여_일치_개수를_계산한다() {
        // given
        Lotto lotto = new Lotto(List.of(1, 3, 5, 7, 9, 11));

        // when
        Rank result = winningNumbers.calculateRank(lotto);

        // then
        assertThat(result).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("일치_개수와_보너스_번호_포함여부에_따라_적절한_Rank를_반환한다")
    @ParameterizedTest(name = "{index} → match={0}, bonus포함={1} → {2}")
    @MethodSource("provideRankTestCases")
    void 일치_개수와_보너스_번호에_따라_적절한_Rank를_반환한다(
            List<Integer> lottoNumbers, Rank expectedRank
    ) {
        // given
        Lotto lotto = new Lotto(lottoNumbers);

        // when
        Rank actualRank = winningNumbers.calculateRank(lotto);

        // then
        assertThat(actualRank).isEqualTo(expectedRank);
    }

    private static Stream<Arguments> provideRankTestCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), Rank.FIRST),   // 6개 일치
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), Rank.SECOND),  // 5개 + 보너스
                Arguments.of(List.of(1, 2, 3, 4, 5, 8), Rank.THIRD),   // 5개
                Arguments.of(List.of(1, 2, 3, 4, 8, 9), Rank.FOURTH),  // 4개
                Arguments.of(List.of(1, 2, 3, 8, 9, 10), Rank.FIFTH),  // 3개
                Arguments.of(List.of(8, 9, 10, 11, 12, 13), Rank.NONE) // 3개 미만
        );
    }
}
