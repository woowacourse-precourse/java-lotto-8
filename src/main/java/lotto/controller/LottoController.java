package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.domain.WinningResult;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        try {
            int purchaseAmount = inputPurchaseAmount();
            Lottos lottos = lottoService.createLottos(purchaseAmount);
            outputView.printLottos(lottos);

            WinningLotto winningLotto = inputWinningNumbers();
            WinningResult result = lottoService.calculateResult(lottos, winningLotto);
            outputView.printWinningResult(result, purchaseAmount);
        } finally {
            Console.close();
        }
    }

    private int inputPurchaseAmount() {
        while (true) {
            try {
                return inputView.getPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto inputWinningNumbers() {
        Lotto winningNumbers = inputView.getWinningNumbers();
        int bonusNumber = inputView.getBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }
}
