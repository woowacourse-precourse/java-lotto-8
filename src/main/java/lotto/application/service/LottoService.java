package lotto.application.service;

import lotto.application.port.inbound.CalculateProfitUseCase;
import lotto.application.port.inbound.GenerateTicketUseCase;
import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;

import java.util.List;

public class LottoService implements LottoUseCase {
    private final GenerateTicketUseCase generateTicketUseCase;
    private final WinningLottoUseCase winningLottoUseCase;
    private final CalculateProfitUseCase calculateProfitUseCase;

    public LottoService(GenerateTicketUseCase generateTicketUseCase, WinningLottoUseCase winningLottoUseCase, CalculateProfitUseCase calculateProfitUseCase) {
        this.generateTicketUseCase = generateTicketUseCase;
        this.winningLottoUseCase = winningLottoUseCase;
        this.calculateProfitUseCase = calculateProfitUseCase;
    }

    @Override
    public long validatePurchaseMoney(long purchaseMoneyValue) {
        return generateTicketUseCase.validatePurchaseMoney(purchaseMoneyValue);
    }

    @Override
    public long calculatePurchaseAbleLottoCount(long purchaseMoneyValue) {
        return generateTicketUseCase.calculatePurchaseAbleLottoCount(purchaseMoneyValue);
    }

    @Override
    public List<LottoRow> createLottoTickets(long purchaseAbleLottoCount) {
        return generateTicketUseCase.createLottoTickets(purchaseAbleLottoCount);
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
    public Result calculateProfitResult(long money, List<LottoRow> lottoRows, WinningLottoRow winningLottoRow) {
        return calculateProfitUseCase.calculateProfitResult(money, lottoRows, winningLottoRow);
    }
}
