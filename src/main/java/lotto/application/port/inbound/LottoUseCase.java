package lotto.application.port.inbound;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;

import java.util.List;

public interface LottoUseCase {

    long calculatePurchaseAbleLottoCount(long purchaseMoneyValue);
    Result compute();

    List<LottoRow> createLottoTickets(long purchaseAbleLottoCount);

    void registerWinningLotto(List<Integer> numbers);

    void registerBonusNumber(int bonusNumber);

}
