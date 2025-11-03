package lotto.application.service;

import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoTicket;
import lotto.domain.lotto.LottoTickets;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LottoTicketsFactory {
    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoTicketsFactory(LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public LottoTickets create(long purchaseAbleLottoCount) {
        return Stream.generate(lottoNumberGenerator::generate)
                .limit(purchaseAbleLottoCount)
                .map(Lotto::new)
                .map(LottoTicket::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), LottoTickets::new));
    }
}
