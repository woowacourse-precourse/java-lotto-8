package lotto.view;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {
    private static final String PURCHASE_MESSAGE = "개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String DIVIDER = "---";
    private static final String RESULT_FORMAT = "%d개 일치%s (%s원) - %d개";
    private static final String BONUS_MATCH_TEXT = ", 보너스 볼 일치";
    private static final String YIELD_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + PURCHASE_MESSAGE);
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(Map<Rank, Integer> statistics, double yield) {
        System.out.println(STATISTICS_HEADER);
        System.out.println(DIVIDER);

        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue; // 낙첨은 출력하지 않음

            String bonusText = rank == Rank.SECOND ? BONUS_MATCH_TEXT : "";
            String formattedPrize = formatPrize(rank.getPrize());
            int count = statistics.getOrDefault(rank, 0);

            System.out.printf((RESULT_FORMAT) + "%n",
                    rank.getMatchCount(), bonusText, formattedPrize, count);
        }

        System.out.printf((YIELD_FORMAT) + "%n", yield);
    }

    private String formatPrize(int prize) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(prize);
    }
}
