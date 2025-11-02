package lotto.model;

import java.util.Arrays;

public enum LottoRank {

    FIRST_PRIZE(6, false, 2000000000),
    SECOND_PRIZE(5, true, 30000000),
    THIRD_PRIZE(5, false, 1500000),
    FOURTH_PRIZE(4, false, 50000),
    FIFTH_PRIZE(3, false, 5000),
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
