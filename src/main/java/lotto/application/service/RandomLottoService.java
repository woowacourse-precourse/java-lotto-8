package lotto.application.service;

import lotto.application.port.inbound.LottoTicketsUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoTicket;
import lotto.domain.lotto.LottoTickets;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RandomLottoService implements LottoTicketsUseCase {
    private final LottoNumberGenerator lottoNumberGenerator;
    private final Provider<LottoTickets> provider;
    private final LottoRowMapper lottoRowMapper;

    public RandomLottoService(LottoNumberGenerator lottoNumberGenerator, Provider<LottoTickets> provider, LottoRowMapper lottoRowMapper) {
        this.lottoNumberGenerator = lottoNumberGenerator;
        this.provider = provider;
        this.lottoRowMapper = lottoRowMapper;
    }

    @Override
    public void registerLottoTickets(long purchaseAbleLottoTicketCount) {
        LottoTickets lottoTickets = Stream.generate(lottoNumberGenerator::generate)
                .limit(purchaseAbleLottoTicketCount)
                .map(Lotto::new)
                .map(LottoTicket::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), LottoTickets::new));

        provider.save(lottoTickets);
    }

    @Override
    public List<LottoRow> crateLottoRow() {
        LottoTickets lottoTickets = getLottoTickets();
        return lottoTickets.asList()
                .stream()
                .map(LottoTicket::value)
                .map(lottoRowMapper::toRow)
                .toList();
    }

    @Override
    public LottoTickets getLottoTickets() {
        return provider.get();
    }

}
