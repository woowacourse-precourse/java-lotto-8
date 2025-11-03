package lotto.domain;

/**
 * 로또 당첨 등수를 나타낸다.
 * <p>
 * 당첨 번호와 일치하는 개수, 보너스 볼 일치 여부에 따라 등수가 결정된다.
 * 3개 미만 일치하면 꽝으로 처리된다.
 */
public enum Rank {

    FIRST(6, 2000000000, false, "6개 일치 (2,000,000,000원)"),
    SECOND(5, 30000000, true, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, 1500000, false, "5개 일치 (1,500,000원)"),
    FOURTH(4, 50000, false, "4개 일치 (50,000원)"),
    FIFTH(3, 5000, false, "3개 일치 (5,000원)"),
    NONE(0, 0, false, "꽝");

    private static final int MINIMUM_MATCH_COUNT = 3;

    private final int matchCount;
    private final int prize;
    private final boolean requiresBonus;
    private final String description;

    /**
     * Rank 열거형 생성자 (기본 private)
     *
     * @param matchCount    당첨 번호 일치 개수
     * @param prize         당첨 금액
     * @param requiresBonus 보너스 볼 일치 필요 여부
     * @param description   등수 및 상금 설명
     */
    Rank(int matchCount, int prize, boolean requiresBonus, String description) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.requiresBonus = requiresBonus;
        this.description = description;
    }

    /**
     * 일치 개수와 보너스 볼 일치 여부로 등수를 반환한다.
     *
     * @param matchCount    당첨 번호 일치 개수
     * @param hasBonusMatch 보너스 볼 일치 여부
     * @return 해당되는 등수
     */
    public static Rank of(int matchCount, boolean hasBonusMatch) {
        if (matchCount < MINIMUM_MATCH_COUNT) {
            return NONE;
        }

        for (Rank rank : values()) {
            if (rank == NONE) {
                continue;
            }

            if (rank.matchesCondition(matchCount, hasBonusMatch)) {
                return rank;
            }
        }

        return NONE;
    }

    /**
     * 주어진 조건이 해당 등수의 조건과 일치하는지 확인한다.
     *
     * @param matchCount    당첨 번호 일치 개수
     * @param hasBonusMatch 보너스 볼 일치 여부
     * @return 해당 등수의 조건과 일치 여부
     */
    private boolean matchesCondition(int matchCount, boolean hasBonusMatch) {
        return this.matchCount == matchCount && this.requiresBonus == hasBonusMatch;
    }

    /**
     * 당첨 금액 반환 (상수)
     *
     * @return 당첨 금액
     */
    public int getPrize() {
        return prize;
    }

    /**
     * 해당 등수 관련 설명 반환
     *
     * @return 등수 설명 (일치개수 및 당첨금액)
     */
    public String getDescription() {
        return description;
    }
}