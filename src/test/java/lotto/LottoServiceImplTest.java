package lotto;

import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.generator.LottoNumberGenerator;
import lotto.service.LottoServiceImpl;
import lotto.service.Result;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class LottoServiceImplTest {
    static class StubGenerator implements LottoNumberGenerator {
        private final List<Integer> seq;
        private int idx = 0;

        StubGenerator(List<Integer> seq) {
            this.seq = seq;
        }

        @Override
        public List<Integer> generate() {
            // 6개 단위로 순차 반환
            List<Integer> sub = seq.subList(idx, idx + 6);
            idx += 6;
            return sub;
        }
    }

    @Test
    @DisplayName("Money.ticketCount() 만큼 티켓 발행")
    void issueTickets() {
        // 2장 발행을 위해 12개의 숫자를 준비
        LottoNumberGenerator gen = new StubGenerator(Arrays.asList(
                1, 2, 3, 4, 5, 6,
                7, 8, 9, 10, 11, 12
        ));
        LottoServiceImpl svc = new LottoServiceImpl(gen);

        List<Lotto> tickets = svc.issueTickets(new Money(2_000));
        assertThat(tickets).hasSize(2);
        assertThat(tickets.get(0).numbers()).containsExactly(1, 2, 3, 4, 5, 6);
        assertThat(tickets.get(1).numbers()).containsExactly(7, 8, 9, 10, 11, 12);
    }

    @Test
    @DisplayName("판정 결과 집계 및 수익률 계산")
    void judgeAndYield() {
        // 티켓 3장: 1등, 2등, 꽝
        LottoNumberGenerator gen = new StubGenerator(Arrays.asList(
                1, 2, 3, 4, 5, 6,    // 1등
                1, 2, 3, 4, 5, 7,    // 2등(5+보너스)
                10, 11, 12, 13, 14, 15 // NONE
        ));
        LottoServiceImpl svc = new LottoServiceImpl(gen);
        List<Lotto> tickets = svc.issueTickets(new Money(3_000));

        WinningNumbers winning = new WinningNumbers(
                Arrays.asList(1, 2, 3, 4, 5, 6), 7);

        Result result = svc.judge(tickets, winning);
        assertThat(result.counts().getOrDefault(Rank.FIRST, 0)).isEqualTo(1);
        assertThat(result.counts().getOrDefault(Rank.SECOND, 0)).isEqualTo(1);
        assertThat(result.counts().getOrDefault(Rank.THIRD, 0)).isEqualTo(0);

        double yield = svc.yieldRate(result, new Money(3_000));
        // (2,000,000,000 + 30,000,000) / 3,000 * 100
        double expected = (2_000_000_000 + 30_000_000) * 100.0 / 3_000;
        assertThat(yield).isEqualTo(expected);
    }
}
