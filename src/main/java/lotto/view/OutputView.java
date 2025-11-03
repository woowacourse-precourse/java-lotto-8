package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;

import java.util.List;

public class OutputView {

    public static void printPurchaseAmount(int purchaseAmount) {
        System.out.println((purchaseAmount / 1000) + "개를 구매했습니다.");
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printWinningNumbers(List<Integer> winningNumbers) {
        System.out.println("당첨 번호: " + winningNumbers);
    }

    public static void printBonusNumber(int bonusNumber) {
        System.out.println("보너스 번호: " + bonusNumber);
    }

    public static void printResult(Result result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) continue; // 낙첨은 통계에서 제외
            int count = result.getRankCount(rank);
            String prize = String.format("%,d원", rank.getPrize());

            if (rank == Rank.SECOND) {
                System.out.printf("%d개 일치, 보너스 볼 일치 (%s) - %d개\n",
                        rank.getMatchCount(), prize, count);
            } else {
                System.out.printf("%d개 일치 (%s) - %d개\n",
                        rank.getMatchCount(), prize, count);
            }
        }

        System.out.printf("총 수익률은 %.1f%%입니다.\n", result.calculateYield());
    }
}