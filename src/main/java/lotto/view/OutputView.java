package lotto.view;

import lotto.config.constants.ErrorMessage;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.Rank;
import lotto.domain.result.LottoResult;
import lotto.config.constants.OutputMessage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class OutputView {

    private OutputView() {}

    public static void printPurchasedLottos(Lottos lottos) {
        System.out.printf(OutputMessage.OUTPUT_PURCHASED_LOTTOS + "\n", lottos.getCount());

        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> numbers = lotto.getNumbers();
            List<Integer> sortedNumbers = new java.util.ArrayList<>(numbers);
            Collections.sort(sortedNumbers);
            System.out.println(sortedNumbers);
        }
    }

    public static void printLottoResult(LottoResult result) {
        System.out.println(OutputMessage.OUTPUT_WINNING_STATISTICS);

        Map<Rank, Long> winningCounts = result.getWinningCounts();

        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) {
                continue;
            }
            String outputFormat = getOutputFormatByRank(rank);
            long count = winningCounts.getOrDefault(rank, 0L);
            System.out.printf(outputFormat + "\n", count);
        }
    }

    public static void printProfitRate(LottoResult result) {
        System.out.printf(OutputMessage.OUTPUT_RATE_OF_RETURN + "\n", result.getProfitRate());
    }

    private static String getOutputFormatByRank(Rank rank) {
        if (rank == Rank.FIFTH) return OutputMessage.OUTPUT_MATCH_3;
        if (rank == Rank.FOURTH) return OutputMessage.OUTPUT_MATCH_4;
        if (rank == Rank.THIRD) return OutputMessage.OUTPUT_MATCH_5;
        if (rank == Rank.SECOND) return OutputMessage.OUTPUT_MATCH_5_BONUS;
        if (rank == Rank.FIRST) return OutputMessage.OUTPUT_MATCH_6;
        throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_UNDEFINED_RANK);
    }
}
