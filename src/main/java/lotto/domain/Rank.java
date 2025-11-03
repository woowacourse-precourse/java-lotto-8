package lotto.domain;

public enum Rank {
    FIRST(6, true, false, Prize.FIRST),       // 6개 일치, 보너스는 무관
    SECOND(5, false, true, Prize.SECOND),     // 5개 + 보너스
    THIRD(5, false, false, Prize.THIRD),      // 5개
    FOURTH(4, false, false, Prize.FOURTH),    // 4개
    FIFTH(3, false, false, Prize.FIFTH),      // 3개
    NONE(0, false, false, Prize.NONE);

    private final int matches;
    private final boolean anyBonus;     // FIRST는 보너스 무관
    private final boolean needsBonus;   // SECOND는 보너스 필요
    private final int prize;

    Rank(int matches, boolean anyBonus, boolean needsBonus, int prize) {
        this.matches = matches;
        this.anyBonus = anyBonus;
        this.needsBonus = needsBonus;
        this.prize = prize;
    }

    public int prize() {
        return prize;
    }

    public static Rank of(int matchCount, boolean bonusMatched) {
        if (matchCount == FIRST.matches) return FIRST;
        if (matchCount == SECOND.matches && bonusMatched) return SECOND;
        if (matchCount == THIRD.matches && !bonusMatched) return THIRD;
        if (matchCount == FOURTH.matches) return FOURTH;
        if (matchCount == FIFTH.matches) return FIFTH;
        return NONE;
    }

}
