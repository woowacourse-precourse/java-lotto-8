package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoTicketsTest {

    @Test
    @DisplayName("로또 티켓 개수를 반환한다")
    void getSize() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                new Lotto(List.of(13, 14, 15, 16, 17, 18))
        );
        LottoTickets tickets = new LottoTickets(lottoList);

        assertThat(tickets.getSize()).isEqualTo(3);
    }

    @Test
    @DisplayName("로또 티켓 목록을 반환한다")
    void getTickets() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );
        LottoTickets tickets = new LottoTickets(lottoList);

        assertThat(tickets.getTickets()).hasSize(2);
    }

    @Test
    @DisplayName("당첨 번호와 비교하여 등수 목록을 반환한다")
    void match() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 6개 일치 -> 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 5개 + 보너스 -> 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8))   // 5개 일치 -> 3등
        );
        LottoTickets tickets = new LottoTickets(lottoList);
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        List<Rank> results = tickets.match(winningLotto);

        assertThat(results).containsExactly(Rank.FIRST, Rank.SECOND, Rank.THIRD);
    }

    @Test
    @DisplayName("모든 티켓이 낙첨일 수 있다")
    void matchAllNone() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15)),
                new Lotto(List.of(20, 21, 22, 23, 24, 25))
        );
        LottoTickets tickets = new LottoTickets(lottoList);
        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        List<Rank> results = tickets.match(winningLotto);

        assertThat(results).containsOnly(Rank.NONE);
    }
}
