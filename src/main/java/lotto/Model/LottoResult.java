package lotto.Model;

import static lotto.Constant.LottoConstant.*;

import java.util.List;

public class LottoResult {
    private List<Rank> ranks;

    public LottoResult(List<Rank> ranks) {
        this.ranks = ranks;
    }

    public int getPrizeMoney() {
        return ranks.stream()
            .mapToInt(Rank::getPrizeMoney)
            .sum();
    }

    public int getRankCount(Rank rank) {
        return (int) ranks.stream()
            .filter(r -> r == rank)
            .count();
    }
}
