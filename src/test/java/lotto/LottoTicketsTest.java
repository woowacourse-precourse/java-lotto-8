package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoTicketsTest {

    @DisplayName("로또 티켓의 개수를 반환한다.")
    @Test
    void 로또_티켓의_개수를_반환한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );
        LottoTickets tickets = new LottoTickets(lottos);

        assertThat(tickets.getSize()).isEqualTo(2);
    }

    @DisplayName("당첨 결과를 계산한다.")
    @Test
    void 당첨_결과를_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 7, 8, 9))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        LottoResult result = tickets.match(winningLotto);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(1);
    }
}