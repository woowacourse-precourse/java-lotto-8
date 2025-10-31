package lotto;

import java.util.Arrays;
import java.util.Optional;

public enum Rank {
    FIRST(6, false, 1,2_000_000_000),
    SECOND(5, true, 2,30_000_000),
    THIRD(5, false, 3,1_500_000),
    FOURTH(4, false, 4,50_000),
    FIFTH(3, false, 5, 5_000);

    private final int matchCount;
    private final boolean matchBonus;
    private final int rank;
    private final long price;

    Rank(int matchCount, boolean matchBonus, int rank, long price) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.rank = rank;
        this.price = price;
    }

    public static Optional<Rank> find(int matchCount,boolean matchBonus){
        return Arrays.stream(Rank.values()).filter(r->r.matchCount == matchCount).filter(r->{
            if(r.matchBonus){
                return matchBonus;
            }
            return true;
        }).findFirst();
    }

    public long getPrice() {
        return price;
    }
}
