package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningStatistics;

import java.text.DecimalFormat;
import java.util.List;

public class OutputView {
    private static final String PURCHASE_COUNT_FORMAT = "\n%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String STATISTICS_FORMAT = "%s - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";
    private static final DecimalFormat PRIZE_FORMAT = new DecimalFormat("#,###");

    public void printLottos(LottoTickets tickets) {
        System.out.printf(PURCHASE_COUNT_FORMAT, tickets.getCount());
        System.out.println();
        printEachLotto(tickets.getTickets());
    }

    private void printEachLotto(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(WinningStatistics statistics) {
        System.out.println(STATISTICS_HEADER);
        printRankStatistics(statistics);
    }

    private void printRankStatistics(WinningStatistics statistics) {
        printRank(Rank.FIFTH, statistics);
        printRank(Rank.FOURTH, statistics);
        printRank(Rank.THIRD, statistics);
        printRank(Rank.SECOND, statistics);
        printRank(Rank.FIRST, statistics);
    }

    private void printRank(Rank rank, WinningStatistics statistics) {
        String rankDescription = getRankDescription(rank);
        int count = statistics.getCount(rank);
        System.out.printf(STATISTICS_FORMAT, rankDescription, count);
        System.out.println();
    }

    private String getRankDescription(Rank rank) {
        String prize = PRIZE_FORMAT.format(rank.getPrize());
        if (rank == Rank.SECOND) {
            return String.format("5개 일치, 보너스 볼 일치 (%s원)", prize);
        }
        return String.format("%d개 일치 (%s원)", rank.getMatchCount(), prize);
    }

    public void printProfitRate(double profitRate) {
        System.out.printf(PROFIT_RATE_FORMAT, profitRate);
        System.out.println();
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
