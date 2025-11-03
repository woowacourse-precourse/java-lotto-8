package lotto.domain;

import lotto.constant.LottoMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class WinningLottoTest {
    private static final int LOTTO_SIZE = 6;
    private static final int START_NUMBER = 1;
    private static final List<Integer> VALID_NUMBERS = range(START_NUMBER, LOTTO_SIZE);

    @Test
    @DisplayName("정상 Lotto와 보너스 번호로 WinningLotto 생성")
    void create() {
        Lotto lotto = Lotto.of(VALID_NUMBERS);
        WinningLotto winningLotto = WinningLotto.of(lotto, 7);

        assertThat(winningLotto).isNotNull();
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    void duplicateBonus() {
        Lotto lotto = Lotto.of(VALID_NUMBERS);

        assertThatThrownBy(() -> WinningLotto.of(lotto, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoMessages.duplicateBonusNumberError());
    }

    @Test
    @DisplayName("당첨 번호 비교 기능")
    void matchRank() {
        List.of(
                new TestCase(VALID_NUMBERS, 7, VALID_NUMBERS, Rank.FIRST),
                new TestCase(VALID_NUMBERS, 7, List.of(1, 2, 3, 4, 5, 7), Rank.SECOND),
                new TestCase(VALID_NUMBERS, 7, List.of(1, 2, 3, 4, 5, 8), Rank.THIRD)
        ).forEach(testLotto ->
                assertThat(WinningLotto.of(testLotto.winningNumbers, testLotto.bonusNumber)
                        .match(Lotto.of(testLotto.userNumbers)))
                        .isEqualTo(testLotto.expectedRank)
        );
    }

    private record TestCase(List<Integer> winningNumbers, int bonusNumber, List<Integer> userNumbers,
                            Rank expectedRank) {
    }

    private static List<Integer> range(int start, int end) {
        return IntStream.rangeClosed(start, end).boxed().toList();
    }
}