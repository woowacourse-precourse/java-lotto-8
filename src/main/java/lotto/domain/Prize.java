package lotto.domain;

public enum Prize {
    none(0,0),
    fifth(5_000,3),
    forth(50_000,4),
    third(1_500_000,5),
    second(30_000_000,5),
    first(2_000_000_000,6);

    private Integer prize;
    private Integer matchCount;

    Prize(Integer prize, Integer matchCount) {
        this.prize = prize;
        this.matchCount = matchCount;
    }

    public Integer getPrize() {
        return prize;
    }

    public String getPrintablePrize() {
        return String.format("%,d", prize);
    }
}