package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.util.LottoConverter;
import lotto.util.LottoValidator;
import lotto.util.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        List<Lotto> lottos = purchaseAndDisplayLottos(purchaseAmount);

        WinningLotto winningLotto = readWinningLottoWithRetry();

        calculateAndDisplayResults(lottos, winningLotto, purchaseAmount);
    }

    private List<Lotto> purchaseAndDisplayLottos(int purchaseAmount) {
        List<Lotto> lottos = lottoMachine.purchaseLottos(purchaseAmount);
        outputView.printPurchasedLottos(lottos);
        return lottos;
    }

    private void calculateAndDisplayResults(List<Lotto> lottos, WinningLotto winningLotto, int purchaseAmount) {
        LottoResult result = lottoMachine.calculateResult(lottos, winningLotto);
        outputView.printStatistics(result);

        double profitRate = result.calculateProfitRate(purchaseAmount);
        outputView.printProfitRate(profitRate);
    }

    private int readPurchaseAmountWithRetry() {
        while (true) {
            try {
                String input = readRawPurchaseAmount();
                return parseAndValidateAmount(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private String readRawPurchaseAmount() {
        return inputView.readPurchaseAmount();
    }

    private int parseAndValidateAmount(String input) {
        InputValidator.validatePurchaseAmountFormat(input);
        int amount = LottoConverter.stringToInt(input);
        LottoValidator.validatePurchaseAmountRules(amount);
        return amount;
    }

    private WinningLotto readWinningLottoWithRetry() {
        List<Integer> winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry(winningNumbers);

        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private List<Integer> readWinningNumbersWithRetry() {
        while (true) {
            try {
                String input = readRawWinningNumbers();
                return parseAndValidateWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private String readRawWinningNumbers() {
        return inputView.readWinningNumbers();
    }

    private List<Integer> parseAndValidateWinningNumbers(String input) {
        InputValidator.validateWinningNumbersFormat(input);
        List<Integer> numbers = LottoConverter.stringToIntegerList(input);
        LottoValidator.validateLottoNumbersRules(numbers);
        return numbers;
    }

    private int readBonusNumberWithRetry(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = readRawBonusNumber();
                return parseAndValidateBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private String readRawBonusNumber() {
        return inputView.readBonusNumber();
    }

    private int parseAndValidateBonusNumber(String input, List<Integer> winningNumbers) {
        InputValidator.validateBonusNumberFormat(input);
        int bonusNumber = LottoConverter.stringToInt(input);
        LottoValidator.validateBonusNumberRules(bonusNumber, winningNumbers);
        return bonusNumber;
    }

}