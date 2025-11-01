package lotto.controller;

import lotto.domain.Money;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public Money inputPurchaseAmount() {
        while (true) {
            try {
                String raw = inputView.readPurchaseAmount();
                int amount = InputParser.parseToInt(raw);
                return Money.from(amount);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
