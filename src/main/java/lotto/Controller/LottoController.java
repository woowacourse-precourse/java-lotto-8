package lotto.Controller;

import lotto.domain.Lotto;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final LottoService service = new LottoService();

    public void run() {
        int amount = retry(InputView::readAmount);
        List<Lotto> tickets = service.issue(amount);
        OutputView.printIssued(tickets);

        WinningNumbers winning = retry(() -> {
            var main = InputView.readWinningNumbers();
            int bonus = InputView.readBonusNumber();
            return new WinningNumbers(main, bonus);
        });

        Result result = service.evaluate(tickets, winning);
        OutputView.printStatistics(result);
        OutputView.printYield(result.yieldPercent(amount));
    }

    private <T> T retry(SupplierWithEx<T> supplier) {
        while (true) {
            try { return supplier.get(); }
            catch (IllegalArgumentException e) { OutputView.printError(e.getMessage()); }
        }
    }

    @FunctionalInterface
    private interface SupplierWithEx<T> { T get(); }
}
