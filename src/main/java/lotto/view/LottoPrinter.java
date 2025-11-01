package lotto.view;

import java.text.DecimalFormat;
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
        System.out.println(lottos.size() + "개를 구매했습니다."); // TODO: 상수화
        for (Lotto lotto : lottos) {
            System.out.println(Arrays.toString(lotto.getNumbers().toArray()));
        }
    }

    public static void printMatchStatistics(HashMap<LottoRank, Integer> matchResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        Arrays.stream(LottoRank.values())
                .filter(rank -> rank != LottoRank.NONE)
                .sorted(Comparator.reverseOrder())
                .forEach(rank -> {
                    int count = matchResult.getOrDefault(rank, 0);
                    System.out.println(rank.getMessage() + " - " + count + "개");
                });
    }

    public static void printProfitRate(double profitRate) {
        DecimalFormat df = new DecimalFormat("##.##");
        System.out.println("총 수익률은 " + df.format(profitRate) + "%입니다.");
    }
}
