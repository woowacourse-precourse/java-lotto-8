package lotto.domain;

public enum Rank {

    FIRST(6, false, 2_000_000_000, "6개 일치"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1_500_000, "5개 일치"),
    FOURTH(4, false, 50_000, "4개 일치"),
    FIFTH(3, false, 5_000, "3개 일치"),
    FAIL(-1, false, 0, "fail");

    private int count;
    private boolean hasBonus;
    private int price;
    private String info;

    Rank(int count, boolean hasBonus, int price, String info) {
        this.count = count;
        this.hasBonus = hasBonus;
        this.price = price;
        this.info = info;
    }

    public String getInfo() {
        return info;
    }

    public int getPrice() {
        return price;
    }

    public static Rank toRank(int count, boolean hasBonus){
        for(Rank rank : Rank.values()){
            if(rank.count == count && rank.hasBonus == hasBonus){
                return rank;
            }
        }
        return FAIL;
    }

}
