package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class WinningNumbersTest {
    private static final String ERROR_PREFIX = "[ERROR]";
    private final Lotto mainNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private final int bonusNumber = 45;
    private final WinningNumbers winning = new WinningNumbers(mainNumbers, bonusNumber);

    static Stream<Arguments> lottoRankTestCases() {
        return Stream.of(
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)), Rank.FIRST),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 45)), Rank.SECOND),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 7)), Rank.THIRD),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 7, 8)), Rank.FOURTH),
                Arguments.of(new Lotto(List.of(1, 2, 3, 7, 8, 9)), Rank.FIFTH),
                Arguments.of(new Lotto(List.of(1, 2, 7, 8, 9, 10)), Rank.NONE),
                Arguments.of(new Lotto(List.of(10, 11, 12, 13, 14, 15)), Rank.NONE)
        );
    }

    @DisplayName("사용자 로또와 당첨 번호를 비교하여 일치 개수에 맞는 등수를 반환한다.")
    @ParameterizedTest(name = "기대 등수: {1}")
    @MethodSource("lottoRankTestCases")
    void 모든_등수_비교_테스트(Lotto userLotto, Rank expectedRank) {
        // when
        Rank result = winning.compare(userLotto);

        // then
        assertThat(result).isEqualTo(expectedRank);
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나는 경우, IllegalArgumentException이 발생한다.")
    @Test
    void 보너스_번호_범위_예외_테스트() {
        // given
        Lotto mainNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> new WinningNumbers(mainNumbers, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);

        assertThatThrownBy(() -> new WinningNumbers(mainNumbers, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);
    }

    @DisplayName("보너스 번호가 메인 번호와 중복되는 경우, IllegalArgumentException이 발생한다.")
    @Test
    void 보너스_번호_중복_예외_테스트() {
        // given
        Lotto mainNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> new WinningNumbers(mainNumbers, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_PREFIX);
    }
}
