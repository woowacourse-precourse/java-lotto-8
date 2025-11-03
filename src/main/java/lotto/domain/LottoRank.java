package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

public enum LottoRank {
    FIRST_RANK(6, false, 200000000, "6개 번호 일치"),
    SECOND_RANK(5, true, 30000000, "5개 번호 일치 + 보너스 번호 일치"),
    THIRD_RANK(5, false, 1500000, "5개 번호 일치"),
    FOURTH_RANK(4, false, 50000, "4개 번호 일치"),
    FIFTH_RANK(3, false, 5000, "3개 번호 일치"),
    NOTHING(0, false, 0, "미당첨");

    private final int sameBallCount;
    private final boolean isBonusBallSame;
    private final long prize;
    private final String message;

    LottoRank(int sameBallCount, boolean isBonusBallSame, long prize, String message) {
        this.sameBallCount = sameBallCount;
        this.isBonusBallSame = isBonusBallSame;
        this.prize = prize;
        this.message = message;
    }

    private static final Map<Integer, LottoRank> BASIC = Map.of(
        6, FIRST_RANK,
        5, THIRD_RANK,
        4, FOURTH_RANK,
        3, FIFTH_RANK
    );

    public long prize() {
        return prize;
    }

    public String message() {
        return message;
    }

    public static LottoRank of(int sameBallCount, boolean isBonusBallSame) {
        if (sameBallCount == 5 && isBonusBallSame) {
            return SECOND_RANK;
        }

        LottoRank lottoRank = BASIC.get(sameBallCount);
        if (lottoRank != null) {
            return lottoRank;
        }

        return NOTHING;
    }

    public static LottoRank[] print() {
        return Arrays.stream(values())
            .filter(lottoRank -> lottoRank != NOTHING)
            .sorted(Comparator
                .comparingInt((LottoRank lottoRank) -> lottoRank.sameBallCount)
                .thenComparing(lottoRank -> lottoRank.isBonusBallSame))
            .toArray(LottoRank[]::new);
    }
}
