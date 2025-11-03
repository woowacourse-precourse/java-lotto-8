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
        // 금액 입력
        int purchaseAmount = InputView.readPurchaseAmount();

        // 로또 발행
        List<Lotto> lottos = LottoStore.buyLottos(purchaseAmount);
        OutputView.printPurchaseAmount(purchaseAmount);
        OutputView.printLottos(lottos);

        // 당첨 번호 입력
        List<Integer> winningNumbers = InputView.readWinningNumbers();
        int bonusNumber = InputView.readBonusNumber(winningNumbers);

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        Result result = new Result();
        result.setPurchaseAmount(purchaseAmount); // ← 여기를 추가
        result.calculate(lottos, winningLotto);

        OutputView.printResult(result);
    }

}
