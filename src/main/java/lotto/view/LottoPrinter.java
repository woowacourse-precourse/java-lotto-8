package lotto.view;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;

public class LottoPrinter {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBER_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "보너스 번호를 입력해 주세요.";
    private static final String PURCHASE_RESULT_SUFFIX = "개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "\n당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";
    private static final String UNIT_COUNT = "개";
    private static final String DELIMITER_MATCH = " - ";
    private static final int DEFAULT_MATCH_COUNT = 0;


    public static void printPurchaseAmountPrompt() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
    }

    public static void printWinningNumberPrompt() {
        System.out.println(WINNING_NUMBER_PROMPT);
    }

    public static void printBonusNumberPrompt() {
        System.out.println(BONUS_NUMBER_PROMPT);
    }

    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + PURCHASE_RESULT_SUFFIX);
        for (Lotto lotto : lottos) {
            System.out.println(Arrays.toString(lotto.getNumbers().toArray()));
        }
    }

    public static void printMatchStatistics(HashMap<LottoRank, Integer> matchResult) {
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_DIVIDER);

        Arrays.stream(LottoRank.values())
                .filter(rank -> rank != LottoRank.NONE)
                .sorted(Comparator.reverseOrder())
                .forEach(rank -> {
                    int count = matchResult.getOrDefault(rank, DEFAULT_MATCH_COUNT);
                    System.out.println(rank.getMessage() + DELIMITER_MATCH + count + UNIT_COUNT);
                });
    }

    public static void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}
