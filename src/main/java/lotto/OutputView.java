package lotto;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    public void printPurchaseResult(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            printLotto(lotto);
        }
    }

    private void printLotto(Lotto lotto) {
        List<Integer> sortedNumbers = lotto.getNumbers().stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedNumbers);
    }

    public void printWinningStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printRankStatistics(result);
        printProfitRate(result);
    }

    private void printRankStatistics(LottoResult result) {
        printRank(Rank.FIFTH, result);
        printRank(Rank.FOURTH, result);
        printRank(Rank.THIRD, result);
        printRank(Rank.SECOND, result);
        printRank(Rank.FIRST, result);
    }

    private void printRank(Rank rank, LottoResult result) {
        System.out.printf("%s (%s원) - %d개%n",
                rank.getDescription(),
                formatNumber(rank.getPrize()),
                result.getCountByRank(rank));
    }

    private String formatNumber(int number) {
        return String.format("%,d", number);
    }

    private void printProfitRate(LottoResult result) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.calculateProfitRate());
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
