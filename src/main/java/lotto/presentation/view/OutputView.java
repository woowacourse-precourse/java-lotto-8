package lotto.presentation.view;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.MatchedResult;
import lotto.domain.Rank;
import lotto.util.LottoNumberConvertor;
import lotto.util.NumberUtil;

public class OutputView {

    private static final String BUY_LOTTO_MESSAGE_PATTERN = "%d개를 구매했습니다.\n";

    private static final String STATISTICS_TITLE = "당첨 통계\n---";
    private static final String RANK_STATISTICS_MESSAGE_PATTERN = "%d개 일치%s (%,d원) - %d개\n";
    private static final String PROFIT_RATE_MESSAGE_PATTERN = "총 수익률은 %s%%입니다.\n";
    private static final String BONUS_BALL_MESSAGE = ", 보너스 볼 일치";
    private static final String EMPTY = "";

    private static final DecimalFormat FORMAT = new DecimalFormat("#.0");

    private OutputView() {
    }

    public static void renderLottos(Lottos lottos) {
        System.out.printf(BUY_LOTTO_MESSAGE_PATTERN, lottos.size());
        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> numbers = LottoNumberConvertor.toInts(lotto.getNumbers());
            List<Integer> sortedNumbers = numbers.stream().sorted().toList();
            System.out.println(sortedNumbers);
        }
    }

    public static void renderStatistics(MatchedResult matchedResult, double profitRate) {
        System.out.println(STATISTICS_TITLE);
        for (Rank rank : Rank.sortedList()) {
            renderRankStatistics(rank, matchedResult);
        }
        renderProfitRate(profitRate);
    }

    private static void renderRankStatistics(Rank rank, MatchedResult matchedResult) {
        System.out.printf(RANK_STATISTICS_MESSAGE_PATTERN, rank.getMatchCount(), getBonusMessage(rank), rank.getPrice(),
                matchedResult.countRank(rank));
    }

    private static String getBonusMessage(Rank rank) {
        if (rank.isMatchBonus()) {
            return BONUS_BALL_MESSAGE;
        }
        return EMPTY;
    }

    private static void renderProfitRate(double profitRate) {
        FORMAT.setRoundingMode(RoundingMode.HALF_UP);
        System.out.printf(PROFIT_RATE_MESSAGE_PATTERN, FORMAT.format(NumberUtil.toPercentage(profitRate)));
    }
}
