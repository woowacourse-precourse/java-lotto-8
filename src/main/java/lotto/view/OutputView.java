package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningStatistics;

import java.text.DecimalFormat;
import java.util.Collections;
import java.util.List;

public class OutputView {
    private static final DecimalFormat PROFIT_RATE_FORMAT = new DecimalFormat("#,##0.0");

    public void printPurchasedLottos(LottoTickets lottoTickets) {
        System.out.println();
        System.out.println(lottoTickets.getCount() + "개를 구매했습니다.");

        for (Lotto lotto : lottoTickets.getTickets()) {
            printLotto(lotto);
        }
    }

    private void printLotto(Lotto lotto) {
        List<Integer> numbers = lotto.getNumbers();
        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .toList();
        System.out.println(sortedNumbers);
    }

    public void printStatistics(WinningStatistics statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        printRankStatistics(Rank.FIFTH, statistics);
        printRankStatistics(Rank.FOURTH, statistics);
        printRankStatistics(Rank.THIRD, statistics);
        printRankStatistics(Rank.SECOND, statistics);
        printRankStatistics(Rank.FIRST, statistics);
    }

    private void printRankStatistics(Rank rank, WinningStatistics statistics) {
        if (rank == Rank.NONE) {
            return;
        }

        String message = createRankMessage(rank);
        int count = statistics.getCount(rank);
        System.out.println(message + " - " + count + "개");
    }

    private String createRankMessage(Rank rank) {
        String matchInfo = rank.getMatchCount() + "개 일치";

        if (rank.isMatchBonus()) {
            matchInfo += ", 보너스 볼 일치";
        }

        String prize = String.format("%,d", rank.getPrize());
        return matchInfo + " (" + prize + "원)";
    }

    public void printProfitRate(double profitRate) {
        String formattedRate = PROFIT_RATE_FORMAT.format(profitRate);
        System.out.println("총 수익률은 " + formattedRate + "%입니다.");
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
