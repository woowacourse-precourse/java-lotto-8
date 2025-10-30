package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoTicket;
import lotto.domain.lotto.LottoTickets;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

class LottoTicketsProviderTest {
    private static Provider<LottoTickets> lottoTicketsProvider;

    @BeforeEach
    void init() {
        lottoTicketsProvider = new LottoTicketsProvider();
    }

    @Test
    @DisplayName("저장 및 조회 테스트")
    void 저장_및_조회_테스트() {
        // give
        LottoTickets lottoTickets = new LottoTickets(List.of(new LottoTicket(new Lotto(List.of(1, 2, 3, 4, 5, 6)))));

        // when
        lottoTicketsProvider.save(lottoTickets);

        // then
        Assertions.assertThat(lottoTicketsProvider.get()).isEqualTo(lottoTickets);

    }

}
