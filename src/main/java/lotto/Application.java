package lotto;

import lotto.service.LottoGameService;
import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.domain.WinningNumbers;

import java.util.List;
import lotto.domain.Lotto;
import java.util.Map;
import lotto.domain.Rank;

public class Application {
    public static void main(String[] args) {
        LottoGameService service = new LottoGameService();

        int purchaseAmount = InputView.readPurchaseAmount();
        List<Lotto> tickets = service.buy(purchaseAmount);
        OutputView.printPurchased(tickets);

        WinningNumbers winning = InputView.readWinningNumbers();
        int bonus = InputView.readBonusNumber(winning);

        Map<Rank, Integer> stat = service.calculateResult(tickets, winning, bonus);
        OutputView.printStats(stat, purchaseAmount);
    }
}
