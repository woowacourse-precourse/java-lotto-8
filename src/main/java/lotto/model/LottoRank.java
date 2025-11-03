package lotto.model;

public enum LottoRank {
    FIRST (2_000_000_000, "6개 일치"),
    SECOND(   30_000_000, "5개 일치, 보너스 볼 일치"),
    THIRD (    1_500_000, "5개 일치"),
    FOURTH(       50_000, "4개 일치"),
    FIFTH (        5_000, "3개 일치"),
    NONE  (            0, "");

    private final int prize;
    private final String description;

    LottoRank(int prize, String description) {
        this.prize = prize;
        this.description = description;
    }

    public int getPrize() { return prize; }
    public String getDescription() { return description; }
}
