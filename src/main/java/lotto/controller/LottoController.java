package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public void run() {
        try {
            long purchaseAmount = handlePurchaseAmountInput();
            List<Lotto> purchasedLottos = lottoService.purchaseLottos(purchaseAmount);
            OutputView.printLottos(purchasedLottos);

            WinningLotto winningLotto = handleWinningLottoInput();

            OutputView.printStatistics(lottoService.calculateResult(purchaseAmount, purchasedLottos, winningLotto));
        } finally {
            camp.nextstep.edu.missionutils.Console.close();
        }
    }

    private long handlePurchaseAmountInput() {
        while (true) {
            try {
                String input = InputView.readPurchaseAmount();
                long amount = lottoService.validateAndGetPurchaseAmount(input);
                OutputView.printPurchaseCount((int) (amount / 1000));
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto handleWinningLottoInput() {
        Lotto winningNumbers = readValidWinningNumbers();
        int bonusNumber = readValidBonusNumber(winningNumbers);

        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto readValidWinningNumbers() {
        while (true) {
            try {
                String input = InputView.readWinningNumbers();
                return lottoService.createWinningLottoFromInput(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readValidBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                String input = InputView.readBonusNumber();
                return lottoService.validateAndGetBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
