package lotto.domain;

public enum Rank {
    FIRST(2_000_000_000, "6개 일치 (2,000,000,000원)"),
    SECOND(30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(1_500_000, "5개 일치 (1,500,000원)"),
    FOURTH(50_000, "4개 일치 (50,000원)"),
    FIFTH(5_000, "3개 일치 (5,000원)");

    private final int prize;
    private final String message;

    Rank(int prize, String message) {
        this.prize = prize;
        this.message = message;
    }

    public static Rank of(int match, boolean bonusMatched) {
        if (match == 6) return FIRST;
        if (match == 5 && bonusMatched) return SECOND;
        if (match == 5) return THIRD;
        if (match == 4) return FOURTH;
        if (match == 3) return FIFTH;
        return null;
    }

    public int prize() {
        return prize;
    }

    public String message() {
        return message;
    }
}
