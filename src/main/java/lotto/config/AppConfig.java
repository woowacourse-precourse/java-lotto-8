package lotto.config;

import lotto.domain.model.support.TicketSupplier;
import lotto.domain.policy.DefaultRankingPolicy;
import lotto.domain.policy.RankingPolicy;
import lotto.infra.RandomTicketSupplier;
import lotto.service.LottoService;

public class AppConfig {
    public TicketSupplier ticketSupplier() {
        return new RandomTicketSupplier();
    }

    public RankingPolicy rankingPolicy() {
        return new DefaultRankingPolicy();
    }

    public LottoService lottoService() {
        return new LottoService(ticketSupplier(), rankingPolicy());
    }
}
