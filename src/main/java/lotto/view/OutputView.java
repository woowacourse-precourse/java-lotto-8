package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoStatistics;
import lotto.model.Rank;

import java.util.List;

public class OutputView {
    public static int printPurchaseNum(int purchaseAmount) {
        int purchaseNum = purchaseAmount / 1000;
        System.out.println(purchaseNum + "개를 구매했습니다.");
        return purchaseNum;
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public static void printWinResults(LottoStatistics statistics) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + statistics.getCount(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + statistics.getCount(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + statistics.getCount(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + statistics.getCount(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + statistics.getCount(Rank.FIRST) + "개");


    }

    public static void printRevenueRate(int purchaseAmount,LottoStatistics statistics) {
        System.out.println("총 수익률은 "+statistics.calculate(purchaseAmount)+"%입니다.");

    }
}

