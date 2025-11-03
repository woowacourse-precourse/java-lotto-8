package lotto;
import lotto.domain.*;
import lotto.service.*;
import lotto.view.*;


public class Application {
    public static void main(String[] args) {
        new Application().run();
    }


    private final InputView in = new InputView();
    private final OutputView out = new OutputView();
    private final LottoMachine machine = new LottoMachine();
    private final ResultCalculator calc = new ResultCalculator();


    public void run() {
        PurchaseAmount amount = readAmountLoop();
        LottoBundle bundle = machine.issue(amount.quantity());
        out.printIssued(bundle);


        WinningNumbers winning = readWinningLoop();
        ResultSummary sum = calc.summarize(bundle, winning);


        out.printStats(sum);
        out.printYield(sum.yieldPercent(amount.amount()));
    }


    private PurchaseAmount readAmountLoop() {
        while (true) {
            try { return new PurchaseAmount(in.readPurchaseAmount()); }
            catch (IllegalArgumentException e) { out.printError(e.getMessage()); }
        }
    }


    private WinningNumbers readWinningLoop() {
        while (true) {
            try { return new WinningNumbers(in.readWinningCsv(), in.readBonus()); }
            catch (IllegalArgumentException e) { out.printError(e.getMessage()); }
        }
    }
}