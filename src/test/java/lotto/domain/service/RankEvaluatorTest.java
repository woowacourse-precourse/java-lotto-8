package lotto.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.domain.model.Lotto;
import lotto.domain.model.LottoTickets;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankEvaluatorTest {

    private final RankEvaluator evaluator = new RankEvaluator();

    @DisplayName("1등: 6개 번호 일치 시 FIRST가 1 증가한다")
    @Test
    void evaluate_firstRank() {
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        ));

        Map<Rank, Integer> result = evaluator.rankEvaluate(tickets, winningNumber);

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
    }

    @DisplayName("2등: 5개 일치 + 보너스 번호 일치 시 SECOND가 1 증가한다")
    @Test
    void evaluate_secondRank() {
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7))
        ));

        Map<Rank, Integer> result = evaluator.rankEvaluate(tickets, winningNumber);

        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
    }

    @DisplayName("3등: 5개 일치 + 보너스 번호 불일치 시 THIRD가 1 증가한다")
    @Test
    void evaluate_thirdRank() {
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 10))
        ));

        Map<Rank, Integer> result = evaluator.rankEvaluate(tickets, winningNumber);

        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
    }

    @DisplayName("4등: 4개 번호 일치 시 FOURTH가 1 증가한다")
    @Test
    void evaluate_fourthRank() {
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 10, 11))
        ));

        Map<Rank, Integer> result = evaluator.rankEvaluate(tickets, winningNumber);

        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
    }

    @DisplayName("5등: 3개 번호 일치 시 FIFTH가 1 증가한다")
    @Test
    void evaluate_fifthRank() {
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12))
        ));

        Map<Rank, Integer> result = evaluator.rankEvaluate(tickets, winningNumber);

        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("꽝: 2개 이하 번호 일치 시 NONE가 1 증가한다")
    @Test
    void evaluate_noRank() {
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 10, 11, 12, 13))
        ));

        Map<Rank, Integer> result = evaluator.rankEvaluate(tickets, winningNumber);

        assertThat(result.get(Rank.NONE)).isEqualTo(1);
    }
}
