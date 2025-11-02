package lotto;

import java.util.List;
import java.util.Map;

public class OutputView {
    private static final String PURCHASE_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계\n---";
    private static final String STATISTICS_FORMAT = "%s (%s원) - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    // 구매한 로또 출력
    public void printLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(String.format(PURCHASE_MESSAGE, lottos.size()));
        for (Lotto lotto : lottos) {
            printLotto(lotto);
        }
    }

    private void printLotto(Lotto lotto) {
        List<Integer> numbers = lotto.getSortedNumbers();
        System.out.println(numbers);
    }

    // 당첨 통계 출력
    public void printStatistics(LottoResult result, double profitRate) {
        System.out.println();
        System.out.println(STATISTICS_HEADER);
        printRankStatistics(result);
        printProfitRate(profitRate);
    }

    private void printRankStatistics(LottoResult result) {
        Map<Rank, Integer> resultMap = result.getResultMap();
        printRankLine(Rank.FIFTH, resultMap.get(Rank.FIFTH));
        printRankLine(Rank.FOURTH, resultMap.get(Rank.FOURTH));
        printRankLine(Rank.THIRD, resultMap.get(Rank.THIRD));
        printRankLine(Rank.SECOND, resultMap.get(Rank.SECOND));
        printRankLine(Rank.FIRST, resultMap.get(Rank.FIRST));
    }

    private void printRankLine(Rank rank, int count) {
        System.out.println(String.format(
                STATISTICS_FORMAT,
                rank.getDescription(),
                formatPrizeMoney(rank.getPrizeMoney()),
                count
        ));
    }

    private String formatPrizeMoney(int prizeMoney) {
        return String.format("%,d", prizeMoney);
    }

    private void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}