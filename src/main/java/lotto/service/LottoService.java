package lotto.service;

import lotto.validation.PurchaseValidator;
import lotto.view.InputView;

public class LottoService {
    private static final int UNIT_PRICE = 1000;

    public int inputPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.inputPurchaseAmount();
                PurchaseValidator.validate(input);
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int calculateLottoCount(int amount) {
        return amount / UNIT_PRICE;
    }
}
