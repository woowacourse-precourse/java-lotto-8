package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningLottoTest {

  @ParameterizedTest
  @MethodSource("provideLottoNumbers")
  @DisplayName("당첨 번호와 보너스 번호를 입력받아 일치하는 번호의 개수와 보너스 번호 일치 여부를 반환해야 한다.")
  void calculate_match_count_and_bonus_match_result(List<Integer> winningNumbers, Integer bonusNumber,
      List<Integer> lottoNumbers, int matchCount, boolean isBonusMatch) {
    WinningLotto winningLotto = new WinningLotto(new Lotto(winningNumbers), bonusNumber);
    Lotto lotto = new Lotto(lottoNumbers);
    LottoMatchResult result = winningLotto.calculateMatchCount(lotto);

    assertThat(result.matchCount()).isEqualTo(matchCount);
    assertThat(result.isBonusMatch()).isEqualTo(isBonusMatch);
  }

  private static Stream<Arguments> provideLottoNumbers() {
    return Stream.of(
        Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, List.of(1, 12, 13, 14, 15, 16), 1, false),
        Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, List.of(1, 7, 13, 14, 15, 16), 1, true),
        Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, List.of(1, 2, 3, 4, 5, 16), 5, false),
        Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, List.of(1, 2, 3, 4, 5, 7), 5, true),
        Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, List.of(1, 2, 3, 4, 5, 6), 6, false));
  }
}
