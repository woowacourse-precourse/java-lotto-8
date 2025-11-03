package lotto.domain;

public enum LottoRank {
    FIFTH("3개 일치 (5,000원)", 5_000),
    FOURTH("4개 일치 (50,000원)", 50_000),
    THIRD("5개 일치 (1,500,000원)", 1_500_000),
    SECOND("5개 일치, 보너스 볼 일치 (30,000,000원)", 30_000_000),
    FIRST("6개 일치 (2,000,000,000원)", 2_000_000_000),
    LOSE("0개 일치", 0);

    private final String resultMessage;
    private final long price;

    LottoRank(String resultMessage, long price) {
        this.resultMessage = resultMessage;
        this.price = price;
    }

    public static LottoRank of(int matchCount, boolean bonusMatch){
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonusMatch) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return LOSE;
    }

    public String getResultMessage(){
        return resultMessage;
    }

    public long getPrice(){
        return price;
    }
}
