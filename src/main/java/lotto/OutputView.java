package lotto;

import java.util.List;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printWinningStatistics(List<Integer> statisticsResult) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (" + String.format("%,d", Rank.THREE_MATCH.getPrizeMoney()) + "원) - " + statisticsResult.get(0) + "개");
        System.out.println("4개 일치 (" + String.format("%,d", Rank.FOUR_MATCH.getPrizeMoney()) + "원) - " + statisticsResult.get(1) + "개");
        System.out.println("5개 일치 (" + String.format("%,d", Rank.FIVE_MATCH.getPrizeMoney()) + "원) - " + statisticsResult.get(2) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (" + String.format("%,d", Rank.FIVE_MATCH_BONUS.getPrizeMoney()) + "원) - " + statisticsResult.get(3) + "개");
        System.out.println("6개 일치 (" + String.format("%,d", Rank.SIX_MATCH.getPrizeMoney()) + "원) - " + statisticsResult.get(4) + "개");
    }

    public void printRateOfReturn(double rateOfReturn) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", rateOfReturn);
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
