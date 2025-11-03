package lotto.application.port.inbound;

import lotto.application.port.inbound.model.LottoRow;

import java.util.List;

public interface CreateTicketUseCase {
    long validatePurchaseMoney(long purchaseMoneyValue);
    long calculatePurchaseAbleLottoCount(long purchaseMoneyValue);
    List<LottoRow> createLottoTickets(long purchaseAbleLottoCount);
}
