package lotto.service;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.random.NumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {

    private static class StubGenerator implements NumberGenerator {
        private final List<Integer> numbers;
        StubGenerator(List<Integer> numbers) { this.numbers = numbers; }
        @Override public List<Integer> generateSixUnique() { return numbers; }
    }

    @Test
    @DisplayName("발권: 8000원 -> 8장, 0원 -> 0장")
    void issue_count() {
        LottoService service = new LottoService(new StubGenerator(List.of(1,2,3,4,5,6)));
        assertThat(service.issue(8000)).hasSize(8);
        assertThat(service.issue(0)).isEmpty();
    }

    @Test
    @DisplayName("판정/수익률: 1장 5개+보너스(2등) -> 상금 3천만, 수익률 계산")
    void evaluate_and_yield() {
        LottoService service = new LottoService(new StubGenerator(List.of(1,2,3,4,5,7)));
        List<Lotto> tickets = List.of(new Lotto(List.of(1,2,3,4,5,7)));
        WinningNumbers winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        Map<Rank,Integer> stats = service.evaluate(tickets, winning);
        assertThat(stats.getOrDefault(Rank.SECOND, 0)).isEqualTo(1);
        double ratio = service.yield(stats, 1000);
        assertThat(ratio).isEqualTo(30_000_000L / 1000.0);
    }
}


