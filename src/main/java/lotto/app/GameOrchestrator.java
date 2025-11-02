package lotto.app;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import lotto.domain.model.Lottos;
import lotto.domain.model.Money;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumbers;
import lotto.domain.service.LottoGenerator;
import lotto.domain.service.LottoMatcher;
import lotto.domain.service.Statistics;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;
import lotto.port.random.NumberPickerPort;

public final class GameOrchestrator {
    private final InputPort in;
    private final OutputPort out;
    private final NumberPickerPort picker;

    public GameOrchestrator(InputPort in, OutputPort out, NumberPickerPort picker) {
        this.in = in;
        this.out = out;
        this.picker = picker;
    }

    public void run() {
        // 1) 금액 입력 (재시도)
        Money money = retry(this::readMoney);

        // 2) 발행 및 구매 결과 출력
        Lottos lottos = generateAndPrintPurchase(money);

        // 3) 당첨 6개 입력 (재시도)
        List<Integer> winningSix = retry(this::readWinningSix);

        // 4) 보너스 입력 (재시도)
        int bonus = retry(() -> readBonus(winningSix));

        // 5) 판정/집계
        Map<Rank, Integer> counts = judgeAndTally(lottos, winningSix, bonus);

        // 6) 통계/수익률 출력
        printStatistics(counts, money);
    }

    // ----- 입력 래퍼들 (예외만 상위 공통 처리로 전달) -----
    private Money readMoney() {
        return in.readMoney();
    }

    private Lottos generateAndPrintPurchase(Money money) {
        LottoGenerator generator = new LottoGenerator(picker);
        int count = money.tickets();
        Lottos lottos = generator.generate(count);
        out.printPurchaseResult(count, lottos.view());
        return lottos;
    }

    private List<Integer> readWinningSix() {
        return in.readWinningSix();
    }

    private int readBonus(List<Integer> winningSix) {
        return in.readBonus(winningSix);
    }

    private Map<Rank, Integer> judgeAndTally(Lottos lottos, List<Integer> winningSix, int bonus) {
        WinningNumbers winning = WinningNumbers.of(winningSix, bonus);
        LottoMatcher matcher = new LottoMatcher();
        return matcher.tally(lottos, winning);
    }

    private void printStatistics(Map<Rank, Integer> counts, Money money) {
        out.printStatisticsHeader();
        Statistics stats = Statistics.of(counts, money);
        BigDecimal yield = stats.yieldPercent();
        out.printStatistics(counts, yield);
    }


    // ----- 공통 재시도 유틸리티 -----
    private <T> T retry(SupplierWithException<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException | IllegalStateException e) {
                // 출력 어댑터가 [ERROR] 접두사를 붙이는 구현이므로 생 메시지 전달
                out.printError(e.getMessage());
            }
        }
    }

    @FunctionalInterface
    private interface SupplierWithException<T> {
        T get();
    }
}
