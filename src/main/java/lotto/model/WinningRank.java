package lotto.model;

public enum WinningRank {
    FIRST(6, false, 2_000_000_000),    // 1등: 6개 번호 일치
    SECOND(5, true, 30_000_000),       // 2등: 5개 번호 + 보너스 번호 일치
    THIRD(5, false, 1_500_000),        // 3등: 5개 번호 일치
    FOURTH(4, false, 50_000),          // 4등: 4개 번호 일치
    FIFTH(3, false, 5_000),            // 5등: 3개 번호 일치
    NONE(0, false, 0);                 // 당첨되지 않음

    private final int matchCount;
    private final boolean bonusMatch;
    private final int prize;

    WinningRank(int matchCount, boolean bonusMatch, int prize) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
    }

    public static WinningRank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) {
            return FIRST;
        }
        // 2등은 5개 일치 + 보너스 번호 일치인 특수한 경우
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }
        if (matchCount == 5) {
            return THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return NONE;
    }

    public int getPrize() {
        return prize;
    }

    // 당첨 통계 출력용 메시지 생성
    public String getStatisticsMessage() {
        if (this == FIRST) {
            return "6개 일치 (2,000,000,000원)";
        }
        if (this == SECOND) {
            return "5개 일치, 보너스 볼 일치 (30,000,000원)";
        }
        if (this == THIRD) {
            return "5개 일치 (1,500,000원)";
        }
        if (this == FOURTH) {
            return "4개 일치 (50,000원)";
        }
        if (this == FIFTH) {
            return "3개 일치 (5,000원)";
        }
        return "";
    }
}