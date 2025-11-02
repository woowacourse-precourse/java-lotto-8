package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.lotto.Lotto;
import lotto.domain.winning.WinningRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoTest {
    private static final Integer BONUS_NUMBER = 10;

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 등수를 확인할 수 있다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("lottoNumbers")
    void 당첨_등수_확인(String title, List<Integer> lottoNumbers, WinningRank expectedRank) {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        Lotto lotto = new Lotto(lottoNumbers);

        WinningRank rank = lotto.getWinningRank(winningNumbers, BONUS_NUMBER);

        assertThat(rank).isEqualTo(expectedRank);
    }

    private static Stream<Arguments> lottoNumbers() {
        return Stream.of(
                Arguments.of("1등: 6개", List.of(1, 2, 3, 4, 5, 6), WinningRank.FIRST),
                Arguments.of("2등: 5개 + 보너스 번호", List.of(1, 2, 3, 4, 5, BONUS_NUMBER), WinningRank.SECOND),
                Arguments.of("3등: 5개", List.of(1, 2, 3, 4, 5, 11), WinningRank.THIRD),
                Arguments.of("4등: 4개", List.of(1, 2, 3, 4, 11, 12), WinningRank.FORTH),
                Arguments.of("5등: 3개", List.of(1, 2, 3, 11, 12, 13), WinningRank.FIFTH),
                Arguments.of("꽝: 2개 이하", List.of(1, 2, 11, 12, 13, 14), WinningRank.NONE),
                Arguments.of("꽝: 2개 이하", List.of(1, 11, 12, 13, 14, 15), WinningRank.NONE),
                Arguments.of("꽝: 2개 이하", List.of(11, 12, 13, 14, 15, 16), WinningRank.NONE)
        );
    }
}
