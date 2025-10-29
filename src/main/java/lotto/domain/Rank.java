package lotto.domain;

// Enum (등수/상금/매칭 규칙 관리)
public enum Rank {
    FIRST, SECOND, THIRD, FOURTH, FIFTH, NONE;

    public long prize() {
        return 0L;
    }

    public static Rank of(int matched, boolean bonusMatched) {
        return NONE;
    }
}
