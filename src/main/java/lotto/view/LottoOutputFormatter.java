package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class LottoOutputFormatter {

    private LottoOutputFormatter() {
    }

    public static String formatPurchaseCount(final int count) {
        return count + "개를 구매했습니다.";
    }

    public static String formatLottoNumbers(final Lotto lotto) {
        // Lotto가 내부에서 정렬을 보장하므로 그대로 toString 사용
        return lotto.getNumbers().toString();
    }

    public static List<String> formatStatisticsHeader() {
        List<String> lines = new ArrayList<>();
        lines.add("당첨 통계");
        lines.add("---");
        return lines;
    }

    public static List<String> formatStatisticsBody(final Map<Rank, Integer> counts) {
        List<String> lines = new ArrayList<>();
        lines.add(lineFor(Rank.FIFTH, "3개 일치", 5_000, counts));
        lines.add(lineFor(Rank.FOURTH, "4개 일치", 50_000, counts));
        lines.add(lineFor(Rank.THIRD, "5개 일치", 1_500_000, counts));
        lines.add(lineFor(Rank.SECOND, "5개 일치, 보너스 볼 일치", 30_000_000, counts));
        lines.add(lineFor(Rank.FIRST, "6개 일치", 2_000_000_000, counts));
        return lines;
    }

    public static String formatYield(final double yield) {
        return "총 수익률은 " + yield + "%입니다.";
    }

    private static String lineFor(final Rank rank,
                                  final String label,
                                  final long prize,
                                  final Map<Rank, Integer> counts) {
        int count = counts.getOrDefault(rank, 0);
        return label + " (" + formatMoney(prize) + ") - " + count + "개";
    }

    private static String formatMoney(final long amount) {
        return String.format("%,d원", amount);
    }
}
