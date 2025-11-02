package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.Lottos;

import java.util.Map;

public class OutputView {
    public static class MessageConstants {
        private MessageConstants() {}

        public static final String PURCHASE_RESULT = "개를 구매했습니다.";
        public static final String STATISTICS_HEADER = "당첨 통계";
        public static final String STATISTICS_DIVIDER = "---";
    }

    public static void printLottos(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.count()+MessageConstants.PURCHASE_RESULT);
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto);
        }
    }

    public static void printResult(Map<LottoRank, Integer> result) {
        System.out.println();
        System.out.println(MessageConstants.STATISTICS_HEADER);
        System.out.println(MessageConstants.STATISTICS_DIVIDER);

        for (LottoRank rank : LottoRank.values()) {
            if (rank == LottoRank.NONE) continue;

            System.out.printf("%s (%,d원) - %d개%n",
                    rank.getMatchMessage(),
                    rank.getReward(),
                    result.getOrDefault(rank, 0)
            );
        }
    }

    public static void printProfit(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%%s%n", profitRate, "입니다.");
    }
}
