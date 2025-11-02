package lotto.controller;

import lotto.domain.Lottos;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;
    private static final String ERROR_INVALID_NUMBER_FORMAT = "구입 금액은 숫자여야 합니다.";
    private static final String ERROR_INVALID_PURCHASE_AMOUNT = "구입 금액은 1,000원 단위여야 합니다.";

    public void run() {
        int purchaseAmount = inputPurchaseAmount();
        Lottos lottos = issueLottos(purchaseAmount);
    }

    private int inputPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.readPurchaseAmount();
                return parsePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private int parsePurchaseAmount(String input) {
        int amount = parseInteger(input);
        validatePurchaseAmount(amount);
        return amount;
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_NUMBER_FORMAT);
        }
    }

    private void validatePurchaseAmount(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_INVALID_PURCHASE_AMOUNT);
        }
    }

    private Lottos issueLottos(int purchaseAmount) {
        Lottos lottos = new Lottos(purchaseAmount);
        OutputView.printPurchaseCount(lottos.getCount());
        OutputView.printLottos(lottos.getLottos());
        return lottos;
    }
}