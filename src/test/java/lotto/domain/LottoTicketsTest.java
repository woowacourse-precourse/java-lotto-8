package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.EnumMap;
import java.util.Arrays;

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

    @Test
    void 당첨_통계_테스트() {
        WinningLotto winning = new WinningLotto(
                LottoFixture.createLotto(1, 2, 3, 4, 5, 6),
                new LottoNumber(7)
        );

        LottoTickets tickets = new LottoTickets(List.of(
                LottoFixture.createLotto(1, 2, 3, 4, 5, 6),
                LottoFixture.createLotto(1, 2, 3, 4, 5, 7),
                LottoFixture.createLotto(1, 2, 3, 43, 44, 45),
                LottoFixture.createLotto(40, 41, 42, 43, 44, 45)
        ));

        Map<Rank, Long> expectedWinningResults = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values()).forEach(rank -> expectedWinningResults.put(rank, 0L));

        expectedWinningResults.put(Rank.MISS, 1L);
        expectedWinningResults.put(Rank.FIFTH, 1L);
        expectedWinningResults.put(Rank.SECOND, 1L);
        expectedWinningResults.put(Rank.FIRST, 1L);


        LottoResult winningResults = tickets.calculateWinningResults(winning);

        assertThat(winningResults.getWinningResults()).isEqualTo(expectedWinningResults);
    }
}
