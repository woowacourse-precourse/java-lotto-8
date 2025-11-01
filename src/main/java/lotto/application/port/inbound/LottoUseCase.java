package lotto.application.port.inbound;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;

import java.util.List;

public interface LottoUseCase {
    long validatePurchaseMoney(long purchaseMoneyValue);

    long calculatePurchaseAbleLottoCount(long purchaseMoneyValue);

    List<LottoRow> createLottoTickets(long purchaseAbleLottoCount);

    LottoRow validateWinningNumbers(List<Integer> numbers);

    WinningLottoRow validateBonusAndCompose(LottoRow lottoRow, int bonusNumber);

    Result calculateProfitResult(long money, List<LottoRow> lottoRows, WinningLottoRow winningLottoRow);
}
