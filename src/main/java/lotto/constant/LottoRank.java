package lotto.constant;

public enum LottoRank {
    FIFTH(3, false, 5_000),
    FOURTH(4, false, 50_000),
    THIRD(5, false, 1_500_000),
    SECOND(5, true, 30_000_000),
    FIRST(6, false, 2_000_000_000);

    private final int matchCount;
    private final boolean matchBonus;
    private final int prize;

    LottoRank(int matchCount, boolean matchBonus, int prize) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prize = prize;
    }

    public String getMessage() {
        String prizeFormatted = String.format("%,d", prize);
        if (matchBonus) {
            return String.format("%d개 일치, 보너스 볼 일치 (%s원) - ", matchCount, prizeFormatted);
        }
        return String.format("%d개 일치 (%s원) - ", matchCount, prizeFormatted);
    }
}


