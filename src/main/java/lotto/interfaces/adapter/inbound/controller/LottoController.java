package lotto.interfaces.adapter.inbound.controller;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.model.Result;
import lotto.interfaces.adapter.inbound.input.ConsoleLottoInput;
import lotto.interfaces.adapter.inbound.retry.RetryExecutor;
import lotto.interfaces.adapter.outbound.output.LottoOutput;

import java.util.List;

public class LottoController {
    private final LottoUseCase lottoUseCase;
    private final ConsoleLottoInput consoleLottoInput;
    private final LottoOutput lottoOutput;
    private final RetryExecutor retryExecutor;

    public LottoController(LottoUseCase lottoUseCase, ConsoleLottoInput consoleLottoInput, LottoOutput lottoOutput, RetryExecutor retryExecutor) {
        this.lottoUseCase = lottoUseCase;
        this.consoleLottoInput = consoleLottoInput;
        this.lottoOutput = lottoOutput;
        this.retryExecutor = retryExecutor;
    }

    public void run() {
        long purchaseAbleLottoCount = purchaseAbleLottoCount();
        List<LottoRow> lottoRows = purchaseRandomLottoTickets(purchaseAbleLottoCount);

        lottoOutput.purchaseLottoTicketsDisplay(lottoRows);

        updateWinningLotto();
        updateBonusNumber();

        Result result = lottoUseCase.compute();
        lottoOutput.resultDisplay(result);
    }

    private long purchaseAbleLottoCount() {
        return retryExecutor.get(() -> {
            lottoOutput.askPurchaseMoneyPrompt();
            long purchase = consoleLottoInput.askPurchaseMoney();
            return lottoUseCase.calculatePurchaseAbleLottoCount(purchase);}, lottoOutput::exceptionDisplay);
    }

    private List<LottoRow> purchaseRandomLottoTickets(long purchaseAbleLottoCount) {
        lottoOutput.purchaseLottoCountDisplay(purchaseAbleLottoCount);
        return retryExecutor.get(() -> lottoUseCase.createLottoTickets(purchaseAbleLottoCount), lottoOutput::exceptionDisplay);
    }

    private void updateWinningLotto() {
        retryExecutor.run(() -> {
            lottoOutput.askWinningLottoPrompt();
            List<Integer> numbers = consoleLottoInput.askNumbers();
            lottoUseCase.registerWinningLotto(numbers);}, lottoOutput::exceptionDisplay);
    }

    private void updateBonusNumber() {
        retryExecutor.run(() -> {
            lottoOutput.askBonusNumberPrompt();
            int bonusNumber = consoleLottoInput.askBonusNumber();
            lottoUseCase.registerBonusNumber(bonusNumber);}, lottoOutput::exceptionDisplay);
    }
}
