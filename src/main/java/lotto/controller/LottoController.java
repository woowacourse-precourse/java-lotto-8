package lotto.controller;

import java.util.List;
import java.util.Set;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoStore;
import lotto.domain.NumberGenerator;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    public void run() {
        int amount = InputView.readPurchaseAmount();

        LottoStore store = new LottoStore(new NumberGenerator());
        List<Lotto> tickets = store.buy(amount);
        OutputView.printPurchased(tickets);

        Set<Integer> wins = InputView.readWinningNumbers();
        int bonus = InputView.readBonusNumber(wins);
        WinningNumbers winning = new WinningNumbers(wins, bonus);

        LottoResult result = new LottoResult();
        for (Lotto t : tickets) {
            int match = winning.countMatch(t);
            boolean bonusMatch = winning.isBonusMatched(t);
            result.accumulate(Rank.of(match, bonusMatch));
        }

        OutputView.printStatistics(result, amount);
    }
}
