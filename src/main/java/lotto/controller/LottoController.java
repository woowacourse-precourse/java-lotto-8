package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.service.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final LottoService lottoService;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {

        int purchaseAmount = readPurchaseAmount();
        List<Lotto> userLottos = issueLottos(purchaseAmount);

        WinningLotto winningLotto = readWinningNumbers();

        showResults(userLottos, winningLotto, purchaseAmount);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                Validator.validatePurchaseAmount(input);
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Lotto> issueLottos(int purchaseAmount) {
        int count = lottoService.calculateLottoCount(purchaseAmount);
        outputView.printPurchaseCount(count);

        List<Lotto> userLottos = lottoService.generateLottos(count);
        outputView.printUserLottos(userLottos);

        return userLottos;
    }

    private WinningLotto readWinningNumbers() {
        Lotto winningNumbers = readMainWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto readMainWinningNumbers() {
        while (true) {
            try {
                String input = inputView.readWinningNumbers();
                List<Integer> numbers = Validator.validateWinningNumbers(input);
                return new Lotto(numbers); 
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int readBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                return Validator.validateBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }


    private void showResults(List<Lotto> userLottos, WinningLotto winningLotto, int purchaseAmount) {
        Map<Rank, Integer> statistics = lottoService.calculateStatistics(userLottos, winningLotto);
        double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount);

        outputView.printStatistics(statistics);
        outputView.printProfitRate(profitRate);
    }
}
