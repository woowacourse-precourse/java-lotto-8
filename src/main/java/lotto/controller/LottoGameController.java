package lotto.controller;

import lotto.util.LottoConverter;
import lotto.util.LottoValidator;
import lotto.util.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        // TODO: 남은 기능 구현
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

}