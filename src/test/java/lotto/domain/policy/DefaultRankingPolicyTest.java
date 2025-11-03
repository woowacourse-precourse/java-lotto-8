package lotto.domain.policy;

import lotto.domain.model.Lotto;
import lotto.domain.model.WinningNumbers;
import lotto.domain.rule.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

public class DefaultRankingPolicyTest {

    private final RankingPolicy policy = new DefaultRankingPolicy();
    private static final WinningNumbers WINNING =
            WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);

    @ParameterizedTest(name = "[{index}] ticket = {0} -> rank = {1}")
    @MethodSource("ticketsAndExpectedRanks")
    @DisplayName("6개 일치면 1등")
    void decide_whenGivenTicket_theReturnsExpectedRank(List<Integer> ticketNumbers, Rank expected) {
        // given
        Lotto ticket = new Lotto(ticketNumbers);

        // when
        Rank actual = policy.decide(ticket, WINNING);

        //then
        assertThat(actual).isEqualTo(expected);
    }

    static Stream<Arguments> ticketsAndExpectedRanks() {
        return Stream.of(
                // 6개 일치 -> 1등
                arguments(List.of(1, 2, 3, 4, 5, 6), Rank.FIRST),
                // 5개 일치 -> 2등 (보너스: 7)
                arguments(List.of(1, 2, 3, 4, 5, 7), Rank.SECOND),
                // 5개만 일치 -> 3등
                arguments(List.of(1, 2, 3, 4, 5, 45), Rank.THIRD),
                // 4개 일치 -> 4등
                arguments(List.of(1, 2, 3, 4, 45, 44), Rank.FOURTH),
                // 3개 일치 -> 5등
                arguments(List.of(1, 2, 3, 45, 44, 43), Rank.FIFTH),
                // 그 외 -> 꽝
                arguments(List.of(1, 2, 45, 44, 43, 42), Rank.MISS)
        );
    }
}
