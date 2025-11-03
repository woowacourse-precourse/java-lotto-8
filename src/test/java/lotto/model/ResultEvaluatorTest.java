package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ResultEvaluatorTest {

    private static List<Integer> nums(int... ns) {
        return java.util.Arrays.stream(ns).boxed().toList();
    }

    @Test
    @DisplayName("여러 티켓에 대한 등수 분포를 정확히 계산한다")
    void evaluate_mixed_distribution() {
        // given: 당첨 번호 1~6, 보너스 7
        WinningLotto winning = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);

        // 티켓 구성: FIRST, SECOND, THIRD, FOURTH, FIFTH, NONE 각각 1장씩
        Lotto first  = new Lotto(nums(1, 2, 3, 4, 5, 6));      // 6개 일치 → FIRST
        Lotto second = new Lotto(nums(1, 2, 3, 4, 5, 7));      // 5개 + 보너스 → SECOND
        Lotto third  = new Lotto(nums(1, 2, 3, 4, 5, 8));      // 5개 → THIRD
        Lotto fourth = new Lotto(nums(1, 2, 3, 4, 8, 9));      // 4개 → FOURTH
        Lotto fifth  = new Lotto(nums(1, 2, 3, 8, 9, 10));     // 3개 → FIFTH
        Lotto none   = new Lotto(nums(8, 9, 10, 11, 12, 13));  // 0개 → NONE

        LottoTickets tickets = new LottoTickets(List.of(first, second, third, fourth, fifth, none));

        // when
        ResultEvaluator evaluator = new ResultEvaluator();
        LottoResult result = evaluator.evaluate(tickets, winning);

        // then
        assertThat(result.countOf(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.countOf(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.countOf(LottoRank.THIRD)).isEqualTo(1);
        assertThat(result.countOf(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(result.countOf(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(result.countOf(LottoRank.NONE)).isEqualTo(1);

        // 분포 합계는 티켓 수와 동일해야 함
        int sum = result.counts().values().stream().mapToInt(Integer::intValue).sum();
        assertThat(sum).isEqualTo(tickets.size());
    }

    @Test
    @DisplayName("모든 티켓이 낙첨이면 NONE만 집계된다")
    void evaluate_all_none() {
        WinningLotto winning = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto a = new Lotto(nums(8, 9, 10, 11, 12, 13));
        Lotto b = new Lotto(nums(14, 15, 16, 17, 18, 19));
        LottoTickets tickets = new LottoTickets(List.of(a, b));

        ResultEvaluator evaluator = new ResultEvaluator();
        LottoResult result = evaluator.evaluate(tickets, winning);

        assertThat(result.countOf(LottoRank.NONE)).isEqualTo(2);
        assertThat(result.countOf(LottoRank.FIRST)).isZero();
        assertThat(result.countOf(LottoRank.SECOND)).isZero();
        assertThat(result.countOf(LottoRank.THIRD)).isZero();
        assertThat(result.countOf(LottoRank.FOURTH)).isZero();
        assertThat(result.countOf(LottoRank.FIFTH)).isZero();
    }

    @Test
    @DisplayName("모든 티켓이 1등이면 FIRST만 집계된다")
    void evaluate_all_first() {
        WinningLotto winning = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto a = new Lotto(nums(1, 2, 3, 4, 5, 6));
        Lotto b = new Lotto(nums(1, 2, 3, 4, 5, 6));
        Lotto c = new Lotto(nums(1, 2, 3, 4, 5, 6));
        LottoTickets tickets = new LottoTickets(List.of(a, b, c));

        ResultEvaluator evaluator = new ResultEvaluator();
        LottoResult result = evaluator.evaluate(tickets, winning);

        assertThat(result.countOf(LottoRank.FIRST)).isEqualTo(3);
        assertThat(result.countOf(LottoRank.NONE)).isZero();
        assertThat(result.countOf(LottoRank.SECOND)).isZero();
        assertThat(result.countOf(LottoRank.THIRD)).isZero();
        assertThat(result.countOf(LottoRank.FOURTH)).isZero();
        assertThat(result.countOf(LottoRank.FIFTH)).isZero();
    }
}
