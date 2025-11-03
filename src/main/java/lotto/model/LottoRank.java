package lotto.model;

/**
 * 로또 당첨 순위 및 상금 정보를 정의하는 Enum 클래스입니다.
 * <p>
 * 각 순위는 일치하는 번호의 개수와 상금액을 포함하며, 일치 개수와 보너스 번호 일치 여부를 기반으로 순위를 결정하는 로직을 제공합니다.
 */
public enum LottoRank {
    /** 6개 번호 일치, 1등 */
    FIRST(6, 2_000_000_000L),
    /** 5개 번호 일치 + 보너스 번호 일치, 2등 */
    SECOND(5, 30_000_000L),
    /** 5개 번호 일치, 3등 */
    THIRD(5, 1_500_000L),
    /** 4개 번호 일치, 4등 */
    FOURTH(4, 50_000L),
    /** 3개 번호 일치, 5등 */
    FIFTH(3, 5_000L),
    /** 2개 이하 번호 일치, 꽝 */
    LOSE(0, 0L);

    private final int matchCount;
    private final long prizeMoney;

    LottoRank(int matchCount, long prizeMoney) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * 일치하는 번호 개수와 보너스 번호 일치 여부를 기반으로 해당 {@link LottoRank} 객체를 반환합니다.
     * <p>
     * 5개가 일치하는 경우, 보너스 번호 일치 여부에 따라 2등과 3등이 구분됩니다.
     *
     * @param matchCount 일치하는 로또 번호의 개수.
     * @param hasBonus   보너스 번호가 일치하는지 여부.
     * @return 결정된 {@link LottoRank} 객체.
     */
    public static LottoRank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5) {
            if (hasBonus) {
                return SECOND;
            }
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return LOSE;
    }
}
