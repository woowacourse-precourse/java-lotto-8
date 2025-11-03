package lotto.view;

import java.util.HashMap;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.RankType;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printResult(HashMap<RankType, Integer> result) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        System.out.println("3개 일치 (5,000원) - " + result.getOrDefault(RankType.FIFTH, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.getOrDefault(RankType.FOURTH, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.getOrDefault(RankType.THIRD, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.getOrDefault(RankType.SECOND, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.getOrDefault(RankType.FIRST, 0) + "개");
    }

    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}
