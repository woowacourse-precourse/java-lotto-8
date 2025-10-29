package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.validation.PurchaseValidator;
import lotto.view.InputView;

import java.util.List;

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

    public List<Lotto> createLottos(int purchaseAmount) {
        return LottoMachine.generateLottos(purchaseAmount);
    }

}
