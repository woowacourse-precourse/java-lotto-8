package lotto;

import java.util.Map;

public class ResultView {

    public static void printResult(Map<LottoRank, Integer> result, double profitRate) {
        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.printf("3개 일치 (5,000원) - %d개%n", result.get(LottoRank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", result.get(LottoRank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", result.get(LottoRank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", result.get(LottoRank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", result.get(LottoRank.FIRST));

        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
