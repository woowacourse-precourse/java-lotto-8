package lotto.view;

import java.util.Arrays;
import lotto.domain.Rank;
import lotto.exception.ErrorCode;

public enum RankDescription {

    FIRST(Rank.FIRST, "%d개 일치 (%,d원) - %d개"),
    SECOND(Rank.SECOND, "%d개 일치, 보너스 볼 일치 (%,d원) - %d개"),
    THIRD(Rank.THIRD, "%d개 일치 (%,d원) - %d개"),
    FOURTH(Rank.FOURTH, "%d개 일치 (%,d원) - %d개"),
    FIFTH(Rank.FIFTH, "%d개 일치 (%,d원) - %d개");

    private final Rank rank;
    private final String formatString;

    RankDescription(Rank rank, String formatString) {
        this.rank = rank;
        this.formatString = formatString;
    }

    public static String format(Rank rank, int count) {
        RankDescription rankDescription = Arrays.stream(values())
                .filter(description -> description.rank == rank)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(ErrorCode.NOT_FOUND_RANK_DESCRIPTION.getMessage()));
        return rankDescription.format(count);
    }

    private String format(int count) {
        return String.format(
                formatString,
                rank.getMatchCount(),
                rank.getPrize(),
                count
        );
    }
}
