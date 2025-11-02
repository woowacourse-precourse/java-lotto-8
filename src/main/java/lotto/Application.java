package lotto;

import java.util.List;
import java.util.Map.Entry;
import lotto.domain.LottoPrize;
import lotto.domain.LottoResult;
import lotto.domain.LottoReward;
import lotto.domain.Lottos;
import lotto.domain.PurchasePrice;
import lotto.domain.WinnerNumber;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        PurchasePrice purchasePrice = InputView.inputPurchasePrice();
        OutputView.printPurchaseCount(purchasePrice.calculateLottoCount());
        Lottos lottos = new Lottos(purchasePrice.calculateLottoCount());
        OutputView.printLottoNumbers(lottos.getLottos());
        WinnerNumber winnerNumber = InputView.inputWinnerNumber();

        List<LottoReward> rewards = lottos.compareWinnerNumbers(winnerNumber);
        LottoResult lottoResult = new LottoResult(rewards);

        OutputView.printLottoStatistics(lottoResult.getLottoResult());
        LottoPrize lottoPrize = lottoResult.calculateTotalPrize();
        OutputView.printLottoProfit(lottoPrize.calculateProfit(purchasePrice.getPurchasePrice()));
    }
}
