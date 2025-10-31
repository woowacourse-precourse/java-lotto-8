package lotto.infrastructure.provider;

import lotto.application.exception.ProviderException;
import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoTicket;
import lotto.domain.lotto.LottoTickets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTicketsProviderTest {
    private Provider<LottoTickets> lottoTicketsProvider;

    @BeforeEach
    void init() {
        lottoTicketsProvider = new LottoTicketsProvider();
    }

    @Test
    @DisplayName("저장 및 조회 테스트")
    void 저장_및_조회_테스트() {
        // give
        LottoTickets lottoTickets = new LottoTickets(List.of(new LottoTicket(new Lotto(List.of(1, 2, 3, 4, 5, 6)))));
        lottoTicketsProvider.save(lottoTickets);

        // when
        LottoTickets actual = lottoTicketsProvider.getOrElseThrow();

        // then
        assertThat(actual).isEqualTo(lottoTickets);
    }

    @Test
    @DisplayName("중복_저장_및_조회_테스트")
    void 중복_저장_및_조회_테스트() {
        // give
        LottoTickets original = new LottoTickets(List.of(new LottoTicket(new Lotto(List.of(1, 2, 3, 4, 5, 6)))));
        lottoTicketsProvider.save(original);
        LottoTickets cover = new LottoTickets(List.of(new LottoTicket(new Lotto(List.of(7, 8, 9, 10, 11, 12)))));
        lottoTicketsProvider.save(cover);

        // when
        LottoTickets actual = lottoTicketsProvider.getOrElseThrow();

        // then
        assertThat(actual).isEqualTo(cover);
    }

    @Test
    @DisplayName("예외 테스트")
    void 예외_테스트() {
        assertThatThrownBy(() -> lottoTicketsProvider.getOrElseThrow())
                .isInstanceOf(ProviderException.class);
                
    }
}
