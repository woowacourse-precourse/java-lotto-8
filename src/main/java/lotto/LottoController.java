package lotto;

import lotto.store.LottoStore;
import lotto.util.Parsers;

import java.util.List;
import java.util.Set;

public class LottoController {

    public void run() {
        int money = readMoney();
        LottoBundle bundle = buyAndPrint(money);

        WinningNumbers winning = readWinning();
        Result result = bundle.evaluate(winning);

        OutputView.printStatistics(result);
        OutputView.printYield(result.yieldRate(money));
    }

    private LottoBundle buyAndPrint(int money) {
        List<Lotto> tickets = LottoStore.buy(money);
        LottoBundle bundle = LottoBundle.of(tickets);
        OutputView.printCount(bundle.size());
        OutputView.printTickets(bundle);
        return bundle;
    }

    private int readMoney() {
        while (true) {
            try {
                return Parsers.parseMoney(InputView.readMoney());
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private WinningNumbers readWinning() {
        while (true) {
            try {
                Set<Integer> main = Parsers.parseNumbers(InputView.readWinningNumbers());
                int bonus = Parsers.parseBonus(InputView.readBonus());
                return new WinningNumbers(main, bonus); // 내부에서 보너스 중복 검증
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
