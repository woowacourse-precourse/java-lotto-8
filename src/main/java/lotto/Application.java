package lotto;

import lotto.domain.BonusNumber;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoStatistics;
import lotto.domain.LottoTickets;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        PurchaseAmount purchaseAmount = InputView.readPurchaseAmount();
        LottoTickets tickets = generateLottoTickets(purchaseAmount);
        OutputView.printLottoTickets(tickets);

        WinningNumbers winningNumbers = InputView.readWinningNumbers();
        BonusNumber bonusNumber = InputView.readBonusNumber(winningNumbers);

        LottoStatistics statistics = new LottoStatistics(tickets, winningNumbers, bonusNumber);
        double profitRate = statistics.calculateProfitRate(purchaseAmount.getAmount());
        OutputView.printStatistics(statistics, profitRate);
    }

    private static LottoTickets generateLottoTickets(PurchaseAmount purchaseAmount) {
        int lottoCount = purchaseAmount.calculateLottoCount();
        return new LottoTickets(LottoGenerator.generateLottos(lottoCount));
    }
}
