package lotto;

import java.util.Arrays;
import java.util.Optional;

public enum Rank {
    FIRST(6, false, 1),
    SECOND(5, true, 2),
    THIRD(5, false, 3),
    FOURTH(4, false, 4),
    FIFTH(3, false, 5);

    private final int matchCount;
    private final boolean matchBonus;
    private final int rank;

    Rank(int matchCount, boolean matchBonus, int rank) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.rank = rank;
    }

    public static Optional<Rank> find(int matchCount,boolean matchBonus){
        return Arrays.stream(Rank.values()).filter(r->r.matchCount == matchCount).filter(r->{
            if(r.matchBonus){
                return matchBonus;
            }
            return true;
        }).findFirst();
    }
}
