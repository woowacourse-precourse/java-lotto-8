package lotto.domain;

import java.util.Arrays;

public enum Rank {
    // Enum 값 정의 (출력 메시지 포맷 포함)
    FIRST(6, 2_000_000_000L, "6개 일치 (%,d원) - %d개\n"),
    SECOND(5, 30_000_000L, "5개 일치, 보너스 볼 일치 (%,d원) - %d개\n"),
    THIRD(5, 1_500_000L, "5개 일치 (%,d원) - %d개\n"),
    FOURTH(4, 50_000L, "4개 일치 (%,d원) - %d개\n"),
    FIFTH(3, 5_000L, "3개 일치 (%,d원) - %d개\n"),
    NONE(0, 0L, "");

    private final int matchCount;
    private final long prizeMoney;
    private final String statisticsFormat;

    Rank(int matchCount, long prizeMoney, String statisticsFormat) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.statisticsFormat = statisticsFormat;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }


    public String getStatisticsMessage(int count) {
        if (this == NONE) return "";
        return String.format(statisticsFormat, prizeMoney, count);
    }


    public static Rank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 5 && hasBonus) {
            return SECOND;
        }

        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount && rank != SECOND)
                .findFirst()
                .orElse(NONE);
    }
}