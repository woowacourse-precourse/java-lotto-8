package lotto.adapter;

import java.text.DecimalFormat;
import lotto.domain.rule.LottoRank;

public class ResultFormatter {
    private static final DecimalFormat ONE_DECIMAL = new DecimalFormat("0.0");

    public String formatRankCount(LottoRank rank, int count) {
        String rankText = getRankText(rank);
        String prizeText = formatPrize(rank.prize());

        return String.format("%s (%s) - %d개", rankText, prizeText, count);
    }

    public String formatProfitRate(double rate) {
        return String.format("총 수익률은 %s%%입니다.", ONE_DECIMAL.format(rate));
    }

    private String getRankText(LottoRank rank) {
        if (rank == LottoRank.SECOND) {
            return "5개 일치, 보너스 볼 일치";
        }

        return defaultRankText(rank);
    }

    private String defaultRankText(LottoRank rank) {
        return switch (rank) {
            case FIRST -> "6개 일치";
            case THIRD -> "5개 일치";
            case FOURTH -> "4개 일치";
            case FIFTH -> "3개 일치";
            default -> "";
        };
    }

    private String formatPrize(long prize) {
        return String.format("%,d원", prize);
    }
}
