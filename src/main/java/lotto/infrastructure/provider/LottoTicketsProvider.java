package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.LottoTickets;

public class LottoTicketsProvider implements Provider<LottoTickets> {
    private LottoTickets lottoTickets;
    public void save(LottoTickets lottoTickets) {
        this.lottoTickets = lottoTickets;
    }
    public LottoTickets get() {
        return lottoTickets;
    }
}
