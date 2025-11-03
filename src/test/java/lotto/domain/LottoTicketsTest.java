package lotto.domain;

import lotto.Lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoTicketsTest {

    @DisplayName("발행된 로또 개수를 반환한다")
    @Test
    void 발행된_로또_개수를_반환한다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6)),
                new Lotto(Arrays.asList(7, 8, 9, 10, 11, 12))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        assertThat(tickets.getCount()).isEqualTo(2);
    }

    @DisplayName("발행된 로또 목록을 반환한다")
    @Test
    void 발행된_로또_목록을_반환한다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        assertThat(tickets.getLottos()).hasSize(1);
    }
}

