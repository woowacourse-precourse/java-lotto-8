package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.util.Constants;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        int numberOfLottos = calculateNumberOfLottos(purchaseAmount);
        List<Lotto> purchasedLottos = lottoMachine.generateLottos(numberOfLottos);
        outputView.printPurchasedLottos(purchasedLottos);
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
