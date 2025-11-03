package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningNumbersTest {

    @Test
    @DisplayName("당첨 번호와 보너스 번호가 중복되지 않으면 정상 생성된다")
    void 당첨번호와_보너스번호가_중복되지_않으면_정상_생성된다() {
        BasicNumbers basicNumbers = new BasicNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);

        WinningNumbers winningNumbers = new WinningNumbers(basicNumbers, bonusNumber);

        assertThat(winningNumbers).isNotNull();
    }

    @Test
    @DisplayName("당첨 번호와 보너스 번호가 중복되면 예외가 발생한다")
    void 당첨번호와_보너스번호가_중복되면_예외가_발생한다() {
        BasicNumbers basicNumbers = new BasicNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(6);

        assertThatThrownBy(() -> new WinningNumbers(basicNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @MethodSource("rankDeterminationCases")
    @DisplayName("등수를 판정한다")
    void 등수를_판정한다(List<Integer> lottoNumbers, Rank expectedRank) {
        BasicNumbers basicNumbers = new BasicNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningNumbers winningNumbers = new WinningNumbers(basicNumbers, bonusNumber);
        Lotto lotto = new Lotto(lottoNumbers);

        Rank rank = winningNumbers.determineRank(lotto);

        assertThat(rank).isEqualTo(expectedRank);
    }

    static Stream<Arguments> rankDeterminationCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), Rank.FIRST),  // 6개 일치
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), Rank.SECOND), // 5개 일치 + 보너스
                Arguments.of(List.of(1, 2, 3, 4, 5, 8), Rank.THIRD),  // 5개 일치
                Arguments.of(List.of(1, 2, 3, 4, 8, 9), Rank.FOURTH), // 4개 일치
                Arguments.of(List.of(1, 2, 3, 8, 9, 10), Rank.FIFTH), // 3개 일치
                Arguments.of(List.of(1, 2, 8, 9, 10, 11), Rank.NONE), // 2개 일치
                Arguments.of(List.of(8, 9, 10, 11, 12, 13), Rank.NONE) // 0개 일치
        );
    }
}
