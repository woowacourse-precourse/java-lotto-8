package lotto.application.service;

import lotto.application.port.inbound.CalculateProfitUseCase;
import lotto.application.port.inbound.CreateTicketUseCase;
import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;

import java.util.List;

public class LottoService implements LottoUseCase {
    private final CreateTicketUseCase createTicketUseCase;
    private final WinningLottoUseCase winningLottoUseCase;
    private final CalculateProfitUseCase calculateProfitUseCase;

    public LottoService(CreateTicketUseCase createTicketUseCase, WinningLottoUseCase winningLottoUseCase, CalculateProfitUseCase calculateProfitUseCase) {
        this.createTicketUseCase = createTicketUseCase;
        this.winningLottoUseCase = winningLottoUseCase;
        this.calculateProfitUseCase = calculateProfitUseCase;
    }

    @Override
    public long validatePurchaseMoney(long purchaseMoneyValue) {
        return createTicketUseCase.validatePurchaseMoney(purchaseMoneyValue);
    }

    @Override
    public long calculatePurchaseAbleLottoCount(long purchaseMoneyValue) {
        return createTicketUseCase.calculatePurchaseAbleLottoCount(purchaseMoneyValue);
    }

    @Override
    public List<LottoRow> createLottoTickets(long purchaseAbleLottoCount) {
        return createTicketUseCase.createLottoTickets(purchaseAbleLottoCount);
    }

    @Override
    public LottoRow validateWinningNumbers(List<Integer> numbers) {
        return winningLottoUseCase.validateWinningNumbers(numbers);
    }

    @Override
    public WinningLottoRow validateBonusAndCompose(LottoRow lottoRow, int bonusNumber) {
        return winningLottoUseCase.validateBonusAndCompose(lottoRow, bonusNumber);
    }

    @Override
    public Result compute(long money, List<LottoRow> lottoRows, WinningLottoRow winningLottoRow) {
        return calculateProfitUseCase.calculateProfitResult(money, lottoRows, winningLottoRow);
    }
}
