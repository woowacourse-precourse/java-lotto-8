package lotto.view;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Rank;

public class OutputView {

    private static final String NEW_LINE = "\n";
    private static final String PURCHASED_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String PROFIT_RATE_MESSAGE_FORMAT = "총 수익률은 %,.1f%%입니다.";

    // 3개 일치 (5,000원) - 0개
    private static final String STATISTICS_FORMAT = "%d개 일치%s (%,d원) - %d개";
    private static final String BONUS_MATCH_MESSAGE = ", 보너스 볼 일치";

    public void printPurchasedLottos(Lottos lottos) {
        System.out.println(NEW_LINE + String.format(PURCHASED_COUNT_MESSAGE, lottos.getCount()));
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getLotto());
        }
    }

    /**
     * 당첨 통계와 각 등수의 결과를 출력합니다.
     */
    public void printStatistics(LottoResult lottoResult) {
        System.out.println(STATISTICS_HEADER);
        Map<Rank, Integer> result = lottoResult.getStatistics();

        List<Rank> ranksToView = List.of(
                Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
        );

        for (Rank rank : ranksToView) {
            System.out.println(formatRankResult(rank, result.getOrDefault(rank, 0)));
        }
    }

    private String formatRankResult(Rank rank, int count) {
        String bonusMessage = "";
        if (rank == Rank.SECOND) {
            bonusMessage = BONUS_MATCH_MESSAGE;
        }

        return String.format(STATISTICS_FORMAT,
                rank.getMatchCount(),
                bonusMessage,
                rank.getPrizeMoney(),
                count);
    }

    public void printProfitRate(double profitRate) {
        // DecimalFormat을 사용하여 소수점 둘째 자리에서 반올림 보장
        DecimalFormat df = new DecimalFormat("#,##0.0");
        System.out.println(String.format(PROFIT_RATE_MESSAGE_FORMAT, profitRate));
    }

    public void printError(String message) {
        System.out.println(message);
    }
}

