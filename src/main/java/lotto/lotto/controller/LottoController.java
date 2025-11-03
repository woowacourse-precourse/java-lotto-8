package lotto.lotto.controller;

import java.util.List;
import lotto.lotto.entity.LottoPurchaseResult;
import lotto.lotto.entity.LottoResult;
import lotto.lotto.entity.LottoWinningDetails;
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
        Lottos lottos = Lottos.purchase(purchaseAmount, new RandomNumberGenerator());
        LottoPurchaseResult purchaseResult = lottos.purchaseResult();
        terminal.printPurchaseResult(purchaseResult);

        AnswerResponse answer = terminal.readAnswer();
        printWinningDetails(lottos.winningResults(answer));
    }

    private void printWinningDetails(List<LottoResult> lottoResults) {
        terminal.printWinningResult(LottoWinningDetails.of(lottoResults));
    }
}
