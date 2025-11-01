package lotto;

import lotto.domain.Lotto;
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
        WinnerNumber winnerNumber = new WinnerNumber(InputView.inputWinningNumbers(), InputView.inputBonusNumber());
    }
}
