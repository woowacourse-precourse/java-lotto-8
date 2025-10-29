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
        PurchaseAmount purchaseAmount = readPurchaseAmountWithRetry();

        Lottos lottos = lottoNumberGenerator.generate(purchaseAmount);
        printGeneratedLottos(lottos);

        WinningNumber winningNumber = readWinningNumberWithRetry();

        LottoResult lottoResult = lottoMatcher.match(lottos, winningNumber);

        outputHandler.printResult(lottoResult);
    }

    private PurchaseAmount readPurchaseAmountWithRetry() {
        return retryOnException(inputHandler::readPurchaseAmount);
    }

    private void printGeneratedLottos(Lottos lottos) {
        outputHandler.printGeneratedLottosNumber(lottos.size());
        for (Lotto lotto : lottos) {
            outputHandler.printGeneratedLotto(lotto);
        }
    }

    private WinningNumber readWinningNumberWithRetry() {
        Lotto lotto = readLottoWithRetry();
        BonusNumber bonusNumber = readBonusNumberWithRetry();
        return new WinningNumber(lotto, bonusNumber);
    }

    private Lotto readLottoWithRetry() {
        return retryOnException(inputHandler::readLotto);
    }

    private BonusNumber readBonusNumberWithRetry() {
        return retryOnException(inputHandler::readBonusNumber);
    }

    private <T> T retryOnException(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputHandler.printError(e.getMessage());
            }
        }
    }

}
