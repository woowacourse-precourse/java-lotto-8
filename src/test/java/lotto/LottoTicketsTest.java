package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoTicketsTest {

    @DisplayName("로또 수량을 반환한다.")
    @Test
    void whenGetCount_thenReturnTicketCount() {
        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                new Lotto(List.of(13, 14, 15, 16, 17, 18))
        );
        LottoTickets lottoTickets = new LottoTickets(tickets);

        assertThat(lottoTickets.getCount()).isEqualTo(3);
    }

    @DisplayName("로또 목록을 반환한다.")
    @Test
    void whenGetTickets_thenReturnAllTickets() {
        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );
        LottoTickets lottoTickets = new LottoTickets(tickets);

        assertThat(lottoTickets.getTickets()).hasSize(2);
        assertThat(lottoTickets.getTickets().get(0).getNumbers())
                .containsExactly(1, 2, 3, 4, 5, 6);
    }
}
