package lotto;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class OutputView {
    public static void outputPurchaseLotto(List<Lotto> lottoList) {
        System.out.println("\n"+lottoList.size()+"개를 구매했습니다.");

        for(Lotto l : lottoList){
            System.out.println(l.toString());
        }
    }

    public static void printStatistics(LottoStatistics statistics) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> rankCounts = statistics.getRankCounts();

        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.NONE) // 꽝은 제외
                .sorted(Comparator.comparingLong(Rank::getPrizeMoney)) // 상금 순으로 정렬
                .forEach(rank -> printRankResult(rank, rankCounts.get(rank)));

        printProfitRate(statistics.getProfitRate());
    }

    private static void printRankResult(Rank rank, int count) {
        String bonusText = "";
        if (rank.isBonusRequired()) {
            bonusText = ", 보너스 볼 일치";
        }

        String prizeMoney = NumberFormat.getInstance().format(rank.getPrizeMoney());

        System.out.printf("%d개 일치%s (%s원) - %d개\n",
                rank.getMatchCount(),
                bonusText,
                prizeMoney,
                count);}

    private static void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}
