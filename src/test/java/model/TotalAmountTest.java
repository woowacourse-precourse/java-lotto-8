package model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lotto.Lotto;
import lotto.Lottos;
import lotto.Rank;
import lotto.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class TotalAmountTest {

    static Stream<Arguments> cases() {
        List<Integer> win = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        return Stream.of(
                // [케이스1] 1장: FIRST
                Arguments.of(
                        List.of(
                                List.of(1, 2, 3, 4, 5, 6) // FIRST
                        ),
                        win, bonus,
                        Rank.FIRST.prize()
                ),
                // [케이스2] 2장: SECOND + FIFTH
                Arguments.of(
                        List.of(
                                List.of(1, 2, 3, 4, 5, 7), // SECOND
                                List.of(1, 2, 3, 8, 9, 10) // FIFTH
                        ),
                        win, bonus,
                        Rank.SECOND.prize() + Rank.FIFTH.prize()
                ),
                // [케이스3] 6장: FIRST + SECOND + THIRD + FOURTH + FIFTH + NONE
                Arguments.of(
                        List.of(
                                List.of(1, 2, 3, 4, 5, 6),  // FIRST
                                List.of(1, 2, 3, 4, 5, 7),  // SECOND
                                List.of(1, 2, 3, 4, 5, 8),  // THIRD
                                List.of(1, 2, 3, 4, 8, 9),  // FOURTH
                                List.of(1, 2, 3, 8, 9, 10), // FIFTH
                                List.of(1, 2, 8, 9, 10, 11) // NONE
                        ),
                        win, bonus,
                        Rank.FIRST.prize()
                                + Rank.SECOND.prize()
                                + Rank.THIRD.prize()
                                + Rank.FOURTH.prize()
                                + Rank.FIFTH.prize()
                                + Rank.NONE.prize()
                )
        );
    }

    @DisplayName("당첨금 합계 검증 테스트")
    @ParameterizedTest
    @MethodSource("cases")
    void 당첨금_합계_검증(List<List<Integer>> ticketNumbers,
                   List<Integer> win, int bonus,
                   long expectedTotal) {
        // given
        var lottos = new Lottos(
                ticketNumbers.stream()
                        .map(Lotto::new)
                        .collect(Collectors.toList())
        );
        var winningNumbers = new WinningNumbers(win, bonus);

        // when
        long total = lottos.totalAmount(winningNumbers);

        // then
        assertThat(total).isEqualTo(expectedTotal);
    }
}
