package lotto;

import java.util.List;
import lotto.domain.Lotto;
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
        for (LottoReward lottoReward : rewards) {
            if (!lottoReward.equals(LottoReward.NONE)) {
                System.out.println(
                        lottoReward.getMatchCount() + "개 맞음, 상금은 : " + lottoReward.getPrizeMoney() + "원 입니다.");
            }
        }
    }
}
