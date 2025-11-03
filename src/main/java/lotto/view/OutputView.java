package lotto.view;

import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.PrizeCalculator;
import lotto.domain.Rank;

public class OutputView {

    private OutputView() {
        throw new AssertionError("[ERROR] OutputView는 인스턴스화 할 수 없습니다.");
    }

    public static void printLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(formatTicket(lotto));
        }
        System.out.println();
    }

    private static String formatTicket(Lotto lotto) {
        return lotto.getNumbers().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }

    public static void printResult(int puttedAmount, PrizeCalculator prizeCalculator) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.println("3개 일치 (5,000원) - " + prizeCalculator.getCount(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + prizeCalculator.getCount(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + prizeCalculator.getCount(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + prizeCalculator.getCount(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + prizeCalculator.getCount(Rank.FIRST) + "개");

        printProfitRate(puttedAmount, prizeCalculator);
    }

    public static void printProfitRate(int puttedAmount, PrizeCalculator prizeCalculator) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", prizeCalculator.calculateProfitRate(puttedAmount));
    }

    public static void printError(String message) {
        System.out.println(message);
    }
}
