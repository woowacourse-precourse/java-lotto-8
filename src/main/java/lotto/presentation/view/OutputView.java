package lotto.presentation.view;

import java.util.List;
import lotto.Lotto;
import lotto.Lottos;
import lotto.MatchedResult;
import lotto.Rank;
import lotto.util.LottoNumberConvertor;

public class OutputView {

    private static final String BUY_LOTTO_MESSAGE_PATTERN = "%d개를 구매했습니다.\n";

    private static final String STATISTICS_TITLE = "당첨 통계";
    private static final String RANK_STATISTICS_MESSAGE_PATTERN = "%d개 일치 (%,d원) - %d개\n";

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

    public static void renderStatistics(MatchedResult matchedResult) {
        System.out.println(STATISTICS_TITLE);
        for (Rank rank : Rank.sortedList()) {
            renderRankStatistics(rank,matchedResult);
        }
    }

    private static void renderRankStatistics(Rank rank, MatchedResult matchedResult) {
        System.out.printf(RANK_STATISTICS_MESSAGE_PATTERN, rank.getMatchCount(), rank.getPrice(), matchedResult.countRank(rank));
    }
}
