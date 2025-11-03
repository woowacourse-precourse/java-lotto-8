package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public final class LottoOutputFormatter {

    private LottoOutputFormatter() {
    }

    public static String formatPurchaseCount(final int count) {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public static String formatLottoNumbers(final Lotto lotto) {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public static List<String> formatStatisticsHeader() {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public static List<String> formatStatisticsBody(final Map<Rank, Integer> counts) {
        throw new UnsupportedOperationException("not implemented yet");
    }

    public static String formatYield(final double yield) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
