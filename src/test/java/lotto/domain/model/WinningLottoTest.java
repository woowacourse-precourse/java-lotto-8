package lotto.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;

class WinningLottoTest {

    private static final List<Integer> VALID_WINNING_NUMBERS = List.of(1, 2, 3, 4, 5, 6);

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void createWinningLottoByBonusOutOfRange(int invalidNumber) {
        assertThatThrownBy(() -> new WinningLotto(VALID_WINNING_NUMBERS, invalidNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호와 보너스 번호가 중복되면 예외가 발생한다.")
    @Test
    void createWinningLottoByBonusDuplicatedWithWinningNumbers() {
        assertThatThrownBy(() -> new WinningLotto(VALID_WINNING_NUMBERS, 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    private final WinningLotto winningLotto = new WinningLotto(VALID_WINNING_NUMBERS, 7);

    @DisplayName("사용자 로또와 비교하여 정확한 Rank를 반환해야 한다.")
    @ParameterizedTest
    @MethodSource("provideLottoAndExpectedRank")
    void shouldReturnCorrectRank(Lotto userLotto, Rank expectedRank) {
        Rank actualRank = winningLotto.determineRank(userLotto);
        assertThat(actualRank).isEqualTo(expectedRank);
    }

    static Stream<Arguments> provideLottoAndExpectedRank() {
        return Stream.of(
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)), Rank.FIRST),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 7)), Rank.SECOND),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 8)), Rank.THIRD),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 10, 11)), Rank.FOURTH),
                Arguments.of(new Lotto(List.of(1, 2, 3, 10, 11, 12)), Rank.FIFTH),
                Arguments.of(new Lotto(List.of(1, 2, 10, 11, 12, 13)), Rank.MISS)
        );
    }
}
