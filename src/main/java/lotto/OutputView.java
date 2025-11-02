package lotto;

import java.text.DecimalFormat;

public class OutputView {
    private static final String PURCHASE_MESSAGE = "\n%d개를 구매했습니다.\n";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String STATISTICS_FORMAT = "%s - %d개";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %s%%입니다.";

    public void printPurchaseCount(int count) {
        System.out.printf(PURCHASE_MESSAGE, count);
    }

    public void printTickets(LottoTickets tickets) {
        tickets.getTickets().forEach(ticket -> System.out.println(ticket));
    }

    public void printStatistics(LottoResult result, int purchaseAmount) {
        System.out.println(STATISTICS_HEADER);
        printRankStatistics(result);
        printProfitRate(result, purchaseAmount);
    }

    private void printRankStatistics(LottoResult result) {
        printRank(Rank.FIFTH, result);
        printRank(Rank.FOURTH, result);
        printRank(Rank.THIRD, result);
        printRank(Rank.SECOND, result);
        printRank(Rank.FIRST, result);
    }

    private void printRank(Rank rank, LottoResult result) {
        String description = getRankDescription(rank);
        int count = result.getCountByRank(rank);
        System.out.println(String.format(STATISTICS_FORMAT, description, count));
    }

    private String getRankDescription(Rank rank) {
        if (rank == Rank.SECOND) {
            return String.format("%d개 일치, 보너스 볼 일치 (%s원)",
                    rank.getMatchCount(), formatPrize(rank.getPrize()));
        }
        return String.format("%d개 일치 (%s원)",
                rank.getMatchCount(), formatPrize(rank.getPrize()));
    }

    private String formatPrize(int prize) {
        return String.format("%,d", prize);
    }

    private void printProfitRate(LottoResult result, int purchaseAmount) {
        double rate = result.calculateProfitRate(purchaseAmount);
        System.out.println(String.format(PROFIT_RATE_MESSAGE, formatRate(rate)));
    }

    private String formatRate(double rate) {
        DecimalFormat df = new DecimalFormat("#,##0.0");
        return df.format(rate);
    }
}