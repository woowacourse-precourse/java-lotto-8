package lotto.controller;

import lotto.util.Constants;
import lotto.view.InputView;

public class LottoController {
    private final InputView inputView;

    public LottoController() {
        this.inputView = new InputView();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        int numberOfLottos = calculateNumberOfLottos(purchaseAmount);
        // TODO 추후 구현 예정
    }

    private int readPurchaseAmount() {
        while(true) {
            try {
                String amount = inputView.readPurchaseAmount();
                return validatePurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int validatePurchaseAmount(String amount) {
        int parsedAmount;
        try {
            parsedAmount = Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Constants.ERROR_INVALID_NUMBER_FORMAT);
        }

        return parsedAmount;
    }

    private int calculateNumberOfLottos(int purchaseAmount) {
        return purchaseAmount / Constants.LOTTO_PRICE;
    }

}
