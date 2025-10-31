package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoTicketsTest {
    private static final int PRICE_PER_TICKET = 1_000;

    @Test
    void 로또_티켓_생성_테스트() {
        Lotto lotto1 = new Lotto(List.of(
                new LottoNumber(1), new LottoNumber(2), new LottoNumber(3),
                new LottoNumber(4), new LottoNumber(5), new LottoNumber(6)));
        Lotto lotto2 = new Lotto(List.of(
                new LottoNumber(1), new LottoNumber(2), new LottoNumber(3),
                new LottoNumber(4), new LottoNumber(5), new LottoNumber(6)));
        List<Lotto> sampleLottos = List.of(lotto1, lotto2);

        LottoTickets tickets = new LottoTickets(sampleLottos);

        assertThat(tickets.size()).isEqualTo(2);
    }
}
