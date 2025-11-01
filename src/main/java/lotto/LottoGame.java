package lotto;

import java.util.List;

public class LottoGame {

    public void start() {
        int purchaseAmount = InputView.inputPurchaseAmount();

        List<Lotto> lottos = LottoMachine.issueLottos(purchaseAmount);
        OutputView.printPurchasedLottos(lottos);

        List<Integer> winningNumbers = InputView.inputWinningNumbers();
        int bonusNumber = InputView.inputBonusNumber(winningNumbers);

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        OutputView.printResult(result);
    }
}