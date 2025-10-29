package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.printf("%d개를 구매했습니다.%n", lottos.size());
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printResult(LottoResult result, int purchaseAmount) {
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> rankCount = result.getRankCount();

        System.out.printf("3개 일치 (5,000원) - %d개%n", rankCount.get(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", rankCount.get(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", rankCount.get(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", rankCount.get(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", rankCount.get(Rank.FIRST));

        double profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }

}
