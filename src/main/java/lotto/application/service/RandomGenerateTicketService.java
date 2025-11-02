package lotto.application.service;

import lotto.application.port.inbound.GenerateTicketUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoTicket;
import lotto.domain.lotto.LottoTickets;

import java.util.List;

public class RandomGenerateTicketService implements GenerateTicketUseCase {
    private final LottoTicketsFactory lottoTicketsFactory;

    public RandomGenerateTicketService(LottoTicketsFactory lottoTicketsFactory) {
        this.lottoTicketsFactory = lottoTicketsFactory;
    }

    @Override
    public long validatePurchaseMoney(long purchaseMoneyValue) {
        new PurchaseMoney(Money.from(purchaseMoneyValue));
        return purchaseMoneyValue;
    }

    @Override
    public long calculatePurchaseAbleLottoCount(long purchaseMoneyValue) {
        PurchaseMoney purchaseMoney = new PurchaseMoney(Money.from(purchaseMoneyValue));
        return purchaseMoney.purchaseAbleLottoTicketCount().value();
    }

    @Override
    public List<LottoRow> createLottoTickets(long purchaseAbleLottoCount) {
        LottoTickets lottoTickets = lottoTicketsFactory.create(purchaseAbleLottoCount);
        return lottoTickets.asList().stream()
                .map(LottoTicket::value)
                .map(this::toRow)
                .toList();
    }

    private LottoRow toRow(Lotto lotto) {
        return new LottoRow(lotto.value());
    }
}
