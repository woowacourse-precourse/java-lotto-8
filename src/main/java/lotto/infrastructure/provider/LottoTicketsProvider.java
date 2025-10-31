package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.LottoTickets;

import java.util.Optional;

public class LottoTicketsProvider implements Provider<LottoTickets> {
    private LottoTickets lottoTickets;
    public void save(LottoTickets lottoTickets) {
        this.lottoTickets = lottoTickets;
    }
    public Optional<LottoTickets> get() {
        return Optional.ofNullable(lottoTickets);
    }
}
