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
    private final LottoGenerator generator;

    public GameOrchestrator(InputPort in, OutputPort out, NumberPickerPort picker) {
        this.in = in;
        this.out = out;
        this.generator = new LottoGenerator(picker);
    }

    public void run() {
        Money money = retry(this::readMoney);
        Lottos lottos = generateAndPrintPurchase(money);
        WinningNumbers winning = readWinningNumbers();
        Map<Rank, Integer> counts = tallyAll(lottos, winning);
        printStatistics(counts, money);
    }

    private Money readMoney() {
        return in.readMoney();
    }

    private List<Integer> readWinningSix() {
        return in.readWinningSix();
    }

    private int readBonus(List<Integer> winningSix) {
        return in.readBonus(winningSix);
    }

    private Lottos generateAndPrintPurchase(Money money) {
        int count = money.tickets();
        Lottos lottos = generator.generate(count);
        out.printPurchaseResult(count, lottos.view());
        return lottos;
    }

    private WinningNumbers readWinningNumbers() {
        List<Integer> six = retry(this::readWinningSix);
        int bonus = retry(() -> readBonus(six));
        return WinningNumbers.of(six, bonus);
    }

    private Map<Rank, Integer> tallyAll(Lottos lottos, WinningNumbers winning) {
        LottoMatcher matcher = new LottoMatcher();
        return matcher.tally(lottos, winning);
    }

    private void printStatistics(Map<Rank, Integer> counts, Money money) {
        out.printStatisticsHeader();
        BigDecimal yield = Statistics.of(counts, money).yieldPercent();
        out.printStatistics(counts, yield);
    }

    private <T> T retry(ThrowingSupplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException | IllegalStateException e) {
                out.printError(e.getMessage());
            }
        }
    }

    @FunctionalInterface
    private interface ThrowingSupplier<T> {
        T get();
    }
}
