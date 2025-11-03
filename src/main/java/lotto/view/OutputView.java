package lotto.view;

import lotto.Lotto;
import lotto.model.Rank;
import lotto.model.Result;

import java.util.List;

public class OutputView {
    private OutputView() {
    }

    public static void printPurchaseResult(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.forEach(lotto -> System.out.println(lotto));
    }

    public static void printStatistics(Result result, int purchaseAmount) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + result.countOf(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.countOf(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.countOf(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.countOf(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.countOf(Rank.FIRST) + "개");
        System.out.println();
        double rate = (double) result.totalPrize() / purchaseAmount * 100.0;
        double rounded = Math.round(rate * 10.0) / 10.0; // 소수점 둘째 자리에서 반올림 → 한 자리 표시
        System.out.println("총 수익률은 " + rounded + "%입니다.");
    }
}
