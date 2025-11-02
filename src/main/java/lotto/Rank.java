package lotto;

/**
 * Rank 열거형(Enum)은 로또의 등수를 정의한다.
 * 각 등수는 일치한 번호 개수, 보너스 번호 일치 여부, 상금 금액을 가지고 있다.
 */
public enum Rank {

    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    /** 일치한 번호 개수 */
    private final int matchCount;

    /** 보너스 번호 일치 여부 */
    private final boolean requiresBonus;

    /** 등수에 따른 상금 금액 */
    private final int prize;

    /**
     * Rank 생성자: 각 등수의 속성을 초기화한다.
     *
     * @param matchCount 일치한 번호 개수
     * @param requiresBonus 보너스 번호 필요 여부
     * @param prize 상금 금액
     */
    Rank(int matchCount, boolean requiresBonus, int prize) {
        this.matchCount = matchCount;
        this.requiresBonus = requiresBonus;
        this.prize = prize;
    }

    /** 상금 금액을 반환한다. */
    public int getPrize() {
        return prize;
    }

    /** 일치 번호 개수를 반환한다. */
    public int getMatchCount() {
        return matchCount;
    }

    /**
     * 일치 번호 수와 보너스 번호 여부를 기반으로 등수를 찾는다.
     *
     * @param matchCount 일치한 번호 개수
     * @param bonusMatch 보너스 번호 일치 여부
     * @return 해당하는 Rank 값
     */
    public static Rank findRank(int matchCount, boolean bonusMatch) {
        if (matchCount == FIRST.matchCount) {
            return FIRST;
        }
        if (matchCount == SECOND.matchCount && bonusMatch) {
            return SECOND;
        }
        if (matchCount == THIRD.matchCount && !bonusMatch) {
            return THIRD;
        }
        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }
        return MISS;
    }

    /**
     * 주어진 일치 개수와 보너스 일치 여부를 기준으로
     * 해당하는 Rank를 반환한다.
     * (SECOND와 THIRD 구분 로직 포함)
     *
     * @param matchCount 일치 번호 개수
     * @param bonusMatch 보너스 번호 일치 여부
     * @return 해당 Rank 값 (없을 시 MISS 반환)
     */
    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        for (Rank rank : values()) {
            if (rank.matchCount == matchCount) {
                if (rank == Rank.SECOND && bonusMatch) {
                    return Rank.SECOND;
                }
                if (rank == Rank.THIRD && !bonusMatch) {
                    return Rank.THIRD;
                }
                if (rank != Rank.SECOND && rank != Rank.THIRD) {
                    return rank;
                }
            }
        }
        return Rank.MISS;
    }
}