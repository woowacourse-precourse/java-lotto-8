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
import org.junit.jupiter.params.provider.MethodSource;

public class CalculateRankTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(List.of(1,2,3,4,5,6), 7,  Rank.FIRST),
                Arguments.of(List.of(1,2,3,4,5,7), 6,  Rank.SECOND),
                Arguments.of(List.of(1,2,3,4,5,7), 8,  Rank.THIRD),
                Arguments.of(List.of(1,2,3,4,7,8), 9,  Rank.FOURTH),
                Arguments.of(List.of(1,2,3,7,8,9), 10, Rank.FIFTH),
                Arguments.of(List.of(1,2,7,8,9,10),11, Rank.NONE)
        );
    }

    @DisplayName("등수 계산")
    @ParameterizedTest
    @MethodSource("cases")
    void 등수_계산_테스트(List<Integer> nums, int bonus, Rank expectedRank) {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(nums, bonus);

        // when
        Rank result = lotto.calculateRank(winningNumbers);

        // then
        assertThat(result).isEqualTo(expectedRank);
    }
}
