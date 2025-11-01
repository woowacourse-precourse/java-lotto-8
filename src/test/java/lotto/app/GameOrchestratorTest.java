package lotto.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;
import lotto.port.random.NumberPickerPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class GameOrchestratorTest {

    // ---------- Fakes ----------
    static class FakePicker implements NumberPickerPort {
        private final Deque<List<Integer>> seq = new ArrayDeque<>();
        FakePicker push(List<Integer> six) { seq.addLast(six); return this; }
        @Override public List<Integer> pickSix() {
            if (seq.isEmpty()) throw new IllegalStateException("no sequence");
            return seq.removeFirst();
        }
    }

    static class FakeInput implements InputPort {
        private final Deque<Object> script = new ArrayDeque<>();
        // enqueue in order: Money(long), List<Integer> winningSix, Integer bonus, OR Throwable to throw once
        FakeInput enqueue(Object v) { script.addLast(v); return this; }

        @Override public lotto.domain.model.Money readMoney() {
            Object v = script.removeFirst();
            if (v instanceof RuntimeException re) throw re;
            if (v instanceof Throwable t) throw new RuntimeException(t);
            long amount = (long) v;
            return lotto.domain.model.Money.of(amount);
        }

        @Override public List<Integer> readWinningSix() {
            Object v = script.removeFirst();
            if (v instanceof RuntimeException re) throw re;
            if (v instanceof Throwable t) throw new RuntimeException(t);
            @SuppressWarnings("unchecked")
            List<Integer> list = (List<Integer>) v;
            return list;
        }

        @Override public int readBonus(List<Integer> winningSix) {
            Object v = script.removeFirst();
            if (v instanceof RuntimeException re) throw re;
            if (v instanceof Throwable t) throw new RuntimeException(t);
            return (int) v;
        }
    }

    static class FakeOutput implements OutputPort {
        final List<String> prompts = new ArrayList<>();
        final List<String> errors = new ArrayList<>();
        int printedPurchaseCount = 0;
        int printedHeaderCount = 0;
        Map<Rank,Integer> lastCounts;
        BigDecimal lastYield;

        @Override public void printPrompt(String message) { prompts.add(message); }
        @Override public void printError(String message) { errors.add(message); }
        @Override public void printPurchaseResult(int count, List<Lotto> tickets) { printedPurchaseCount++; }
        @Override public void printStatisticsHeader() { printedHeaderCount++; }
        @Override public void printStatistics(Map<Rank, Integer> counts, BigDecimal yieldPercent) {
            lastCounts = new EnumMap<>(counts);
            lastYield = yieldPercent;
        }
    }
    // ---------- End Fakes ----------

    @Nested
    @DisplayName("정상 플로우")
    class HappyPath {
        @Test
        @DisplayName("금액→발행→당첨→보너스→통계 출력까지 예외 없이 수행")
        void run_success() {
            // 2장 구매(2,000원)
            FakeInput in = new FakeInput()
                    .enqueue(2_000L)                          // money
                    .enqueue(List.of(1,2,3,4,5,6))            // winning
                    .enqueue(7);                              // bonus
            FakeOutput out = new FakeOutput();
            FakePicker picker = new FakePicker()
                    .push(List.of(1,2,3,10,11,12))           // 티켓1 (3개 일치)
                    .push(List.of(1,2,3,4,5,6));             // 티켓2 (6개 일치 = 1등)

            GameOrchestrator app = new GameOrchestrator(in, out, picker);

            assertThatCode(app::run).doesNotThrowAnyException();

            // 출력 훅이 정상 호출되었는지
            assertThat(out.printedPurchaseCount).isEqualTo(1);
            assertThat(out.printedHeaderCount).isEqualTo(1);
            // 집계 검증: 1등 1개, 5등 1개
            assertThat(out.lastCounts.getOrDefault(Rank.FIRST, 0)).isEqualTo(1);
            assertThat(out.lastCounts.getOrDefault(Rank.FIFTH, 0)).isEqualTo(1);
            // 수익률: (2,000,000,000 + 5,000) / 2,000 * 100 = 100000250.0%
            assertThat(out.lastYield).isEqualTo("100000250.0");
        }
    }

    @Nested
    @DisplayName("재입력 정책")
    class RetryPolicy {
        @Test
        @DisplayName("당첨 6개에서 한 번 예외 발생 시 에러 출력 후 그 단계부터 재입력하여 진행")
        void retry_from_failed_stage() {
            FakeInput in = new FakeInput()
                    .enqueue(1_000L)                           // money OK
                    .enqueue(new IllegalArgumentException("잘못된 당첨 입력")) // winning 실패 1회
                    .enqueue(List.of(1,2,3,4,5,6))             // winning 성공
                    .enqueue(7);                                // bonus OK
            FakeOutput out = new FakeOutput();
            FakePicker picker = new FakePicker()
                    .push(List.of(8,21,23,41,42,43));          // 한 장

            GameOrchestrator app = new GameOrchestrator(in, out, picker);
            app.run();

            // 에러 1회 출력, 이후 정상 진행
            assertThat(out.errors).hasSize(1);
            assertThat(out.printedPurchaseCount).isEqualTo(1);
            assertThat(out.printedHeaderCount).isEqualTo(1);
            // 낙첨/등수 집계가 존재(값은 케이스에 따라 달라질 수 있음) — 최소 수익률 null 아님
            assertThat(out.lastCounts).isNotNull();
            assertThat(out.lastYield).isNotNull();
        }
    }
}
