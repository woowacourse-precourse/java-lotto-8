package lotto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Map;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;

public class OutputView {
    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printResult(List<Lotto> lottos, WinningNumbers winning, int amount) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Lotto lotto : lottos) {
            Rank rank = Rank.of(winning.matchCount(lotto), winning.isBonusMatch(lotto));
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printRank(result, Rank.FIFTH, "3개 일치 (5,000원)");
        printRank(result, Rank.FOURTH, "4개 일치 (50,000원)");
        printRank(result, Rank.THIRD, "5개 일치 (1,500,000원)");
        printRank(result, Rank.SECOND, "5개 일치, 보너스 볼 일치 (30,000,000원)");
        printRank(result, Rank.FIRST, "6개 일치 (2,000,000,000원)");

        long totalPrize = result.entrySet().stream()
                .mapToLong(e -> e.getKey().getPrize() * e.getValue())
                .sum();

        String rate = formatRate(totalPrize, amount);
        System.out.println("총 수익률은 " + rate + "입니다.");
    }

    private void printRank(Map<Rank, Integer> result, Rank rank, String message) {
        System.out.println(message + " - " + result.getOrDefault(rank, 0) + "개");
    }

    private String formatRate(long totalPrize, int amount) {
        double percentage = (double) totalPrize / amount * 100;
        BigDecimal rounded = BigDecimal.valueOf(percentage).setScale(1, RoundingMode.HALF_UP);
        return NumberFormat.getNumberInstance(Locale.KOREA).format(rounded) + "%";
    }
}
