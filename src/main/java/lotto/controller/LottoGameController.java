package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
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
        // TODO: 남은 기능 구현
    }

    private List<Lotto> purchaseAndDisplayLottos(int purchaseAmount) {
        List<Lotto> lottos = lottoMachine.purchaseLottos(purchaseAmount);
        outputView.printPurchasedLottos(lottos);
        return lottos;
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