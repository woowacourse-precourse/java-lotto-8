package lotto.view;

import lotto.Lotto;
import lotto.LottoResult;
import lotto.Lottos;
import lotto.Rank;

public class OutputView {
    private OutputView() {
    }

    public static void printLottos(Lottos lottos) {
        System.out.println("8개를 구매했습니다.");
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printStatistics(LottoResult result) {
        System.out.println("당첨 통계");
        System.out.println("---------");

        // 순서 고정
        Rank[] order = {Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST};
        for (Rank rank : order) {
            int count = result.getResult().getOrDefault(rank, 0);
            if (rank == Rank.SECOND) {
                System.out.printf("5개 일치, 보너스 볼 일치 (%s원) - %d개%n",
                        String.format("%,d", rank.getAward()), count);
            } else {
                System.out.printf("%d개 일치 (%s원) - %d개%n",
                        rank.getMatch(), String.format("%,d", rank.getAward()), count);
            }
        }
    }

    public static void printEarningRate(double earningRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", earningRate);
    }
}
