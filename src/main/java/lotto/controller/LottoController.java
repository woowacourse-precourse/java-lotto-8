package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoStore;
import lotto.domain.Result;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    public void run() {
        // 1. 금액 입력
        int purchaseAmount = InputView.readPurchaseAmount();

        // 2. 로또 발행
        List<Lotto> lottos = LottoStore.buyLottos(purchaseAmount);
        OutputView.printPurchaseAmount(purchaseAmount);
        OutputView.printLottos(lottos);

        // 3. 당첨 번호 입력
        List<Integer> winningNumbers = InputView.readWinningNumbers();
        int bonusNumber = InputView.readBonusNumber(winningNumbers);

        // 4. 당첨 번호 및 보너스 번호 출력
        OutputView.printWinningNumbers(winningNumbers);
        OutputView.printBonusNumber(bonusNumber);


        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        Result result = new Result();
        result.calculate(lottos, winningLotto);

        OutputView.printResult(result);
    }

}
