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
        assertThat(tickets.count()).isEqualTo(2);
    }

    @DisplayName("각 로또에 대해 작업을 수행한다")
    @Test
    void 각_로또에_대해_작업을_수행한다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        int[] count = {0};
        tickets.forEachLotto(lotto -> count[0]++);
        assertThat(count[0]).isEqualTo(1);
    }
}

