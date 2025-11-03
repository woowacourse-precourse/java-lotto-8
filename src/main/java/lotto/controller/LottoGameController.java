package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.validator.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final InputValidator inputValidator;
    private final LottoService lottoService;

    public LottoGameController(InputView inputView, OutputView outputView,
                               InputValidator inputValidator, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputValidator = inputValidator;
        this.lottoService = lottoService;
    }

    public void run() {
        int purchaseAmount = getValidPurchaseAmount();
        Lottos userLottos = buyLottos(purchaseAmount);

        WinningLotto winningLotto = getValidWinningLotto();

        showWinningResult(userLottos, winningLotto, purchaseAmount);
    }

    private int getValidPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                return inputValidator.validatePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lottos buyLottos(int purchaseAmount) {
        Lottos lottos = lottoService.buyLottos(purchaseAmount);
        outputView.printPurchasedLottos(lottos);
        return lottos;
    }

    private WinningLotto getValidWinningLotto() {
        Lotto winningNumbers = getValidWinningNumbers();
        int bonusNumber = getValidBonusNumber(winningNumbers.getNumbers());

        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto getValidWinningNumbers() {
        while (true) {
            try {
                String input = inputView.readWinningNumbers();
                List<Integer> numbers = inputValidator.validateWinningNumbers(input);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int getValidBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                return inputValidator.validateBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private void showWinningResult(Lottos userLottos, WinningLotto winningLotto, int purchaseAmount) {
        LottoResult result = lottoService.calculateWinningResult(userLottos, winningLotto);
        outputView.printWinningStatistics(result, purchaseAmount);
    }
}