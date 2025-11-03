package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;

public class OutputView {

  public void printLottos(List<Lotto> lottos) {
    System.out.println("\n" + lottos.size() + "개를 구매했습니다.");

    lottos.forEach(lotto -> {
      System.out.println(lotto.getNumbers());
    });
  }

  public void printWinningStatistics(Map<LottoRank, Integer> winningStatistics) {
    System.out.println("\n당첨 통계");
    System.out.println(("---"));
    System.out.println(
        "3개 일치 (5,000원) - " + winningStatistics.getOrDefault(LottoRank.FIFTH, 0) + "개");
    System.out.println(
        "4개 일치 (50,000원) - " + winningStatistics.getOrDefault(LottoRank.FOURTH, 0) + "개");
    System.out.println(
        "5개 일치 (1,500,000원) - " + winningStatistics.getOrDefault(LottoRank.THIRD, 0) + "개");
    System.out.println(
        "5개 일치, 보너스 볼 일치 (30,000,000원) - " + winningStatistics.getOrDefault(LottoRank.SECOND, 0)
            + "개");
    System.out.println(
        "6개 일치 (2,000,000,000원) - " + winningStatistics.getOrDefault(LottoRank.FIRST, 0) + "개");
  }

  public void printProfit(double profit) {
    System.out.printf("총 수익률은 %.1f%%입니다.\n", profit);
  }
}
