package lotto.application.service;

import lotto.application.port.inbound.LottoTicketsUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoTicket;
import lotto.domain.lotto.LottoTickets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


class RandomLottoServiceTest {
    private static final LottoNumberGenerator FIXED_GENERATOR = () -> List.of(1, 2, 3, 4, 5, 6);
    private Provider<LottoTickets> lottoTicketsProvider;
    private LottoTicketsUseCase lottoTicketsUseCase;

    @BeforeEach
    void init() {
        lottoTicketsProvider = new MockitoLottoTicketsProvider();
        lottoTicketsUseCase = new RandomLottoService(FIXED_GENERATOR, lottoTicketsProvider, new LottoRowMapper());
    }


    @ParameterizedTest
    @DisplayName("저장 및 조회 테스트")
    @ValueSource(ints = {1,5,10})
    void 저장_및_조회_테스트(int n) {
        // give
        lottoTicketsUseCase.registerLottoTickets(n);

        // when
        List<LottoRow> lottoRows = lottoTicketsUseCase.crateLottoRow();

        LottoTickets lottoTicketsByUseCase = lottoTicketsUseCase.getLottoTickets();
        LottoTickets lottoTicketsByProvider = lottoTicketsProvider.get();

        // then
        assertThat(lottoRows).isNotNull();
        assertThat(lottoTicketsByUseCase).isNotNull();
        assertThat(lottoTicketsByProvider).isNotNull();

        assertThat(lottoRows).size().isEqualTo(n);
        assertThat(lottoTicketsByUseCase.asList().getFirst())
                .extracting(LottoTicket::value)
                .extracting(Lotto::value)
                .isEqualTo(FIXED_GENERATOR.generate());
        assertThat(lottoTicketsByUseCase).isEqualTo(lottoTicketsByProvider);
    }



    private static final class MockitoLottoTicketsProvider implements Provider<LottoTickets> {
        private LottoTickets lottoTickets;
        @Override
        public void save(LottoTickets lottoTickets) {
            this.lottoTickets = lottoTickets;
        }

        @Override
        public LottoTickets get() {
            return lottoTickets;
        }
    }

}
