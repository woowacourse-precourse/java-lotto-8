package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoTicketsTest {
    @Test
    void 로또_티켓_생성_테스트() {
        Lotto lotto1 = LottoFixture.createLotto(1, 2, 3, 4, 5, 6);
        Lotto lotto2 = LottoFixture.createLotto(1, 2, 3, 4, 5, 6);
        List<Lotto> sampleLottos = List.of(lotto1, lotto2);

        LottoTickets tickets = new LottoTickets(sampleLottos);

        assertThat(tickets.size()).isEqualTo(2);
    }
}
