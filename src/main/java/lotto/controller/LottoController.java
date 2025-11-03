package lotto.controller;

import lotto.Config;
import lotto.Lotto;
import lotto.LottoMachine;
import lotto.LottoResult;
import lotto.WinningLotto;
import lotto.utils.Parser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Parser parser;
    private final LottoMachine lottoMachine;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.parser = new Parser();
        this.lottoMachine = new LottoMachine();
    }
    
    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        int lottoCount = lottoMachine.getLottoCount(purchaseAmount);
        outputView.printLottoCount(lottoCount);

        List<Lotto> userLottos = lottoMachine.generateLottos(purchaseAmount);
        outputView.printLottos(userLottos);

        Lotto winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry(winningNumbers);
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        LottoResult result = new LottoResult(userLottos, winningLotto);

        outputView.printStatistics(result.getStats());
        double profitRate = result.calculateProfitRate(purchaseAmount);
        outputView.printProfitRate(profitRate);
    }
    
    private int readPurchaseAmountWithRetry() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                int amount = parser.parseInteger(input);
                validatePurchaseAmount(amount);
                return amount;
            } catch (NumberFormatException e) {
                outputView.printErrorMessage(Config.ERROR_NOT_A_NUMBER);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private void validatePurchaseAmount(int amount) {
        if (amount < Config.MIN_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException(Config.ERROR_AMOUNT_TOO_LOW);
        }
        if (amount % Config.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(Config.ERROR_INVALID_AMOUNT_UNIT);
        }
    }

    private Lotto readWinningNumbersWithRetry() {
        while (true) {
            try {
                String input = inputView.readWinningNumbers();
                List<Integer> numbers = parser.parseNumbers(input);
                return new Lotto(numbers);
            } catch (NumberFormatException e) {
                outputView.printErrorMessage(Config.ERROR_NOT_A_NUMBER);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }


    private int readBonusNumberWithRetry(Lotto winningNumbers) {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                int bonusNumber = parser.parseInteger(input);
                validateBonusNumber(bonusNumber, winningNumbers);
                return bonusNumber;
            } catch (NumberFormatException e) {
                outputView.printErrorMessage(Config.ERROR_NOT_A_NUMBER);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private void validateBonusNumber(int bonusNumber, Lotto winningNumbers) {
        if (bonusNumber < Config.LOTTO_MIN_NUMBER || bonusNumber > Config.LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(Config.ERROR_INVALID_NUMBER_RANGE);
        }
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(Config.ERROR_BONUS_DUPLICATE);
        }
    }
}