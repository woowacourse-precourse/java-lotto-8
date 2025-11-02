package lotto.model;

import java.util.Arrays;

public enum LottoRank {

    FIRST_PRIZE(6, false, 2_000_000_000),
    SECOND_PRIZE(5, true, 30_000_000),
    THIRD_PRIZE(5, false, 1_500_000),
    FOURTH_PRIZE(4, false, 50_000),
    FIFTH_PRIZE(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchesCount;
    private final boolean hasBonusNumber;
    private final int prize;

    LottoRank(int matchesCount, boolean hasBonusNumber, int prize) {
        this.matchesCount = matchesCount;
        this.hasBonusNumber = hasBonusNumber;
        this.prize = prize;
    }

    public static LottoRank of(int matchesCount, boolean hasBonusNumber) {
        return Arrays.stream(values())
                .filter(lottoRank -> lottoRank.matchesCount == matchesCount)
                .filter(lottoRank -> lottoRank.hasBonusNumber == hasBonusNumber)
                .findAny()
                .orElse(NONE);
    }

    public int getPrize() {
        return this.prize;
    }
}
