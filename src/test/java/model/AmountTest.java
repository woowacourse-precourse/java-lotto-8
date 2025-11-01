package model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import lotto.Lotto;
import lotto.Rank;
import lotto.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class AmountTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, 1, Rank.FIRST.prize()),
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), 6, 2, Rank.SECOND.prize()),
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), 8, 3, Rank.THIRD.prize()),
                Arguments.of(List.of(1, 2, 3, 4, 7, 8), 9, 4, Rank.FOURTH.prize()),
                Arguments.of(List.of(1, 2, 3, 7, 8, 9), 10, 5, Rank.FIFTH.prize()),
                Arguments.of(List.of(1, 2, 7, 8, 9, 10), 11, 0, Rank.NONE.prize())
        );
    }

    @DisplayName("등수별 상금 반환값 테스트")
    @ParameterizedTest(name = "[{index}] rank={2} , amount={3}")
    @MethodSource("cases")
    void 등수별_당첨금액_확인(List<Integer> nums, int bonus,int rank, long expectedAmount) {
        // given: 내 로또는 고정
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(nums, bonus);

        // when
        long amount = lotto.amount(winningNumbers);

        // then
        assertThat(amount).isEqualTo(expectedAmount);
    }
}
