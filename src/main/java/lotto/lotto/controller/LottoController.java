package lotto.lotto.controller;

import lotto.lotto.entity.LottoPurchaseResult;
import lotto.lotto.entity.Lottos;
import lotto.lotto.entity.Money;
import lotto.lotto.response.AnswerResponse;
import lotto.number.generator.RandomNumberGenerator;
import lotto.view.Terminal;

public class LottoController {
    private final Terminal terminal;

    public LottoController(Terminal terminal) {
        this.terminal = terminal;
    }

    public void run() {
        Money purchaseAmount = Money.of(terminal.readPurchaseAmount());
        LottoPurchaseResult purchaseResult = Lottos.purchase(purchaseAmount, new RandomNumberGenerator())
                .purchaseResult();
        terminal.printPurchaseResult(purchaseResult);

        AnswerResponse answer = terminal.readAnswer();
    }
}
