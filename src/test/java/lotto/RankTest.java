package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RankTest {
  @ParameterizedTest
  @MethodSource("provideLottoMatchResult")
  @DisplayName("일치한 번호의 개수와 보너스 번호 일치 여부를 입력받아 당첨 등수를 반환해야 한다.")
  void calculate_rank(LottoMatchResult matchResult, Rank expectedRank) {
    assertThat(Rank.valueOf(matchResult)).isEqualTo(expectedRank);
  }

  private static Stream<Arguments> provideLottoMatchResult() {
    return Stream.of(
        Arguments.of(new LottoMatchResult(6, false), Rank.FIRST),
        Arguments.of(new LottoMatchResult(5, true), Rank.SECOND),
        Arguments.of(new LottoMatchResult(5, false), Rank.THIRD),
        Arguments.of(new LottoMatchResult(4, false), Rank.FOURTH),
        Arguments.of(new LottoMatchResult(3, false), Rank.FIFTH),
        Arguments.of(new LottoMatchResult(0, false), Rank.MISS));
  }
}
