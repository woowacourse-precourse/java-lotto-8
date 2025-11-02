package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoTicketsTest {

    @DisplayName("로또 티켓 묶음을 생성한다")
    @Test
    void createLottoTickets() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );

        LottoTickets tickets = new LottoTickets(lottos);

        assertThat(tickets.getCount()).isEqualTo(2);
    }

    @DisplayName("로또 장수를 반환한다")
    @Test
    void getCount() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                new Lotto(List.of(13, 14, 15, 16, 17, 18))
        );

        LottoTickets tickets = new LottoTickets(lottos);

        assertThat(tickets.getCount()).isEqualTo(3);
    }

    @DisplayName("티켓 목록을 반환한다")
    @Test
    void getTickets() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));
        List<Lotto> lottos = List.of(lotto1, lotto2);

        LottoTickets tickets = new LottoTickets(lottos);
        List<Lotto> result = tickets.getTickets();

        assertThat(result).hasSize(2);
        assertThat(result).contains(lotto1, lotto2);
    }

    @DisplayName("당첨 통계를 생성한다")
    @Test
    void generateStatistics() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),    // 6개 일치 - 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),    // 5개 일치 + 보너스 - 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 10)),   // 5개 일치 - 3등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)),  // 4개 일치 - 4등
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 3개 일치 - 5등
                new Lotto(List.of(1, 2, 10, 11, 12, 13)),// 2개 일치 - 낙첨
                new Lotto(List.of(1, 10, 11, 12, 13, 14)),// 1개 일치 - 낙첨
                new Lotto(List.of(10, 11, 12, 13, 14, 15))// 0개 일치 - 낙첨
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);

        assertThat(statistics.getCount(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.NONE)).isEqualTo(3);
    }

    @DisplayName("모두 낙첨인 당첨 통계를 생성한다")
    @Test
    void generateStatisticsWithAllNone() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15)),
                new Lotto(List.of(20, 21, 22, 23, 24, 25)),
                new Lotto(List.of(30, 31, 32, 33, 34, 35))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);

        assertThat(statistics.getCount(Rank.NONE)).isEqualTo(3);
        assertThat(statistics.getCount(Rank.FIRST)).isEqualTo(0);
    }

    @DisplayName("같은 등수가 여러 개인 당첨 통계를 생성한다")
    @Test
    void generateStatisticsWithMultipleSameRank() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 3개 일치 - 5등
                new Lotto(List.of(1, 2, 3, 13, 14, 15)), // 3개 일치 - 5등
                new Lotto(List.of(1, 2, 3, 16, 17, 18))  // 3개 일치 - 5등
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);

        assertThat(statistics.getCount(Rank.FIFTH)).isEqualTo(3);
    }

    @DisplayName("빈 티켓으로 당첨 통계를 생성한다")
    @Test
    void generateStatisticsWithEmptyTickets() {
        List<Lotto> lottos = List.of();
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);

        assertThat(statistics.getTotalPrize()).isEqualTo(0);
        assertThat(statistics.getCount(Rank.FIRST)).isEqualTo(0);
    }

    @DisplayName("5개 일치하지만 보너스가 불일치하면 3등이다")
    @Test
    void generateStatisticsWithFiveMatchesWithoutBonus() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 10))  // 5개 일치, 보너스 불일치 - 3등
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);

        assertThat(statistics.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.SECOND)).isEqualTo(0);
    }

    @DisplayName("5개 일치하고 보너스가 일치하면 2등이다")
    @Test
    void generateStatisticsWithFiveMatchesWithBonus() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7))  // 5개 일치, 보너스 일치 - 2등
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);

        assertThat(statistics.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.THIRD)).isEqualTo(0);
    }
}
