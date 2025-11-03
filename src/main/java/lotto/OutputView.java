package lotto;

import lotto.Lotto;
import lotto.LottoTickets;
import lotto.Rank;

import java.util.Arrays;
import java.util.Map;

public class OutputView {
    private static final String PURCHASE_COUNT_FORMAT = "\n%d개를 구매했습니다.%n";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String RANK_FORMAT = "%s (%,d원) - %d개%n";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.%n";

    public void printPurchasedTickets(LottoTickets tickets) {
        System.out.printf(PURCHASE_COUNT_FORMAT, tickets.getSize());
        tickets.getTickets().forEach(this::printLotto);
    }

    private void printLotto(Lotto lotto) {
        System.out.println(lotto.getNumbers());
    }

    public void printStatistics(Map<Rank, Long> statistics, double profitRate) {
        System.out.println(STATISTICS_HEADER);
        Arrays.stream(Rank.values())
                .filter(Rank::isWinning)
                .sorted((r1, r2) -> Integer.compare(r1.getPrize(), r2.getPrize()))
                .forEach(rank -> printRank(rank, statistics.getOrDefault(rank, 0L)));
        System.out.printf(PROFIT_RATE_FORMAT, profitRate);
    }

    private void printRank(Rank rank, long count) {
        System.out.printf(RANK_FORMAT, rank.getDescription(), rank.getPrize(), count);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}