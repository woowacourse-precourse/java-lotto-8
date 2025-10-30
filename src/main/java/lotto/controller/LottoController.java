package lotto.controller;

import java.util.function.Supplier;
import lotto.domain.LottoResult;
import lotto.domain.PurchaseAmount;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.WinningNumber;
import lotto.handler.InputHandler;
import lotto.handler.OutputHandler;
import lotto.service.LottoMatcher;
import lotto.service.LottoNumberGenerator;

public class LottoController {

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final LottoNumberGenerator lottoNumberGenerator;
    private final LottoMatcher lottoMatcher;

    public LottoController(InputHandler inputHandler, OutputHandler outputHandler,
                           LottoNumberGenerator lottoNumberGenerator, LottoMatcher lottoMatcher) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.lottoNumberGenerator = lottoNumberGenerator;
        this.lottoMatcher = lottoMatcher;
    }

    public void run() {
        PurchaseAmount purchaseAmount = readWithRetry(inputHandler::readPurchaseAmount);

        Lottos lottos = lottoNumberGenerator.generate(purchaseAmount);
        printGeneratedLottos(lottos);

        WinningNumber winningNumber = readWinningNumber();

        LottoResult lottoResult = lottoMatcher.match(lottos, winningNumber);
        outputHandler.printResult(lottoResult, purchaseAmount);
    }

    private void printGeneratedLottos(Lottos lottos) {
        outputHandler.printGeneratedLottosNumber(lottos.size());
        outputHandler.printGeneratedLottos(lottos);
    }

    private WinningNumber readWinningNumber() {
        Lotto winningLotto = readWithRetry(inputHandler::readLotto);
        BonusNumber bonusNumber = readWithRetry(inputHandler::readBonusNumber);
        return new WinningNumber(winningLotto, bonusNumber);
    }

    private <T> T readWithRetry(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputHandler.printError(e.getMessage());
            }
        }
    }

}
