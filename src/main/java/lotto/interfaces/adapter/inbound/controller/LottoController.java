package lotto.interfaces.adapter.inbound.controller;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;
import lotto.interfaces.adapter.inbound.input.LottoInput;
import lotto.interfaces.adapter.inbound.retry.RetryExecutor;
import lotto.interfaces.adapter.outbound.output.LottoOutput;

import java.util.List;

public class LottoController {
    private final LottoUseCase lottoUseCase;
    private final LottoInput lottoInput;
    private final LottoOutput lottoOutput;
    private final RetryExecutor retryExecutor;

    public LottoController(LottoUseCase lottoUseCase, LottoInput lottoInput, LottoOutput lottoOutput, RetryExecutor retryExecutor) {
        this.lottoUseCase = lottoUseCase;
        this.lottoInput = lottoInput;
        this.lottoOutput = lottoOutput;
        this.retryExecutor = retryExecutor;
    }

    public void run() {
        long purchaseMoney = readPurchaseMoney();
        long purchaseAbleLottoCount = purchaseAbleLottoCount(purchaseMoney);
        lottoOutput.purchaseLottoCountDisplay(purchaseAbleLottoCount);

        List<LottoRow> lottoRows = createLottoTickets(purchaseAbleLottoCount);
        lottoOutput.purchaseLottoTicketsDisplay(lottoRows);

        LottoRow lottoRow = readWinningNumbers();
        WinningLottoRow winningLottoRow = readBonusAndComposeWinningLotto(lottoRow);

        Result result = computeResult(purchaseMoney, lottoRows, winningLottoRow);
        lottoOutput.resultDisplay(result);
    }

    private long readPurchaseMoney() {
        return retryExecutor.get(() -> {
            lottoOutput.askPurchaseMoneyPrompt();
            long purchaseMoneyValue = lottoInput.askPurchaseMoney();
            return lottoUseCase.validatePurchaseMoney(purchaseMoneyValue);
        }, lottoOutput::exceptionDisplay);
    }

    private long purchaseAbleLottoCount(long purchaseMoney) {
        return lottoUseCase.calculatePurchaseAbleLottoCount(purchaseMoney);
    }

    private List<LottoRow> createLottoTickets(long purchaseAbleLottoCount) {
        return retryExecutor.get(() -> lottoUseCase.createLottoTickets(purchaseAbleLottoCount), lottoOutput::exceptionDisplay);
    }

    private LottoRow readWinningNumbers() {
        return retryExecutor.get(() -> {
            lottoOutput.askWinningLottoPrompt();
            List<Integer> numbers = lottoInput.askNumbers();
            return lottoUseCase.validateWinningNumbers(numbers);
        }, lottoOutput::exceptionDisplay);
    }

    private WinningLottoRow readBonusAndComposeWinningLotto(LottoRow winningNumbers) {
        return retryExecutor.get(() -> {
            lottoOutput.askBonusNumberPrompt();
            int bonusNumber = lottoInput.askBonusNumber();
            return lottoUseCase.validateBonusAndCompose(winningNumbers, bonusNumber);
        }, lottoOutput::exceptionDisplay);
    }

    private Result computeResult(long purchaseMoney, List<LottoRow> lottoRows, WinningLottoRow winningLottoRow) {
        return lottoUseCase.compute(purchaseMoney, lottoRows, winningLottoRow);
    }
}
