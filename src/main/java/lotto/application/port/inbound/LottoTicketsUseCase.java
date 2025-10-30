package lotto.application.port.inbound;

import lotto.application.port.inbound.model.LottoRow;
import lotto.domain.lotto.LottoTickets;

import java.util.List;

public interface LottoTicketsUseCase {
    void registerLottoTickets(long purchaseAbleLottoTicketCount);

    List<LottoRow> crateLottoRow();

    LottoTickets getLottoTickets();

}
