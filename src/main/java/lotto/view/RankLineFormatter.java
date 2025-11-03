package lotto.view;

import lotto.domain.rule.Rank;

import java.text.NumberFormat;
import java.util.Locale;

public class RankLineFormatter {
    private RankLineFormatter() {}
    private static final NumberFormat KOR = NumberFormat.getInstance(Locale.KOREA);

    public static String lineOf(Rank rank) {
        if (rank.isMiss()) return "꽝";
        StringBuilder sb = new StringBuilder()
                .append(rank.getMatchCount())
                .append("개 일치");
        if(rank.isBonusRequired()) {
            sb.append(", 보너스 볼 일치");
        }
        return sb.append(" (")
                .append(KOR.format(rank.getPrize()))
                .append("원)")
                .toString();
    }
}
