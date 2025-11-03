package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoPrize;

import java.util.List;
import java.util.Map;

public class OutputView {

    public static void printPurchaseCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public static void printLottos(List<Lotto> lottos) {
        lottos.forEach(lotto -> System.out.println(lotto.toList()));
        System.out.println();
    }

    public static void printResult(Map<LottoPrize, Integer> result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", result.get(LottoPrize.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", result.get(LottoPrize.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", result.get(LottoPrize.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", result.get(LottoPrize.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", result.get(LottoPrize.FIRST));
    }

    public static void printProfitRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }

    public static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }
}
