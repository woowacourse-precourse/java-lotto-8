package lotto;

import java.util.ArrayList;
import java.util.List;

public class WinningResult {
    private final List<LottoRank> ranks;

    public WinningResult() {
        this.ranks = new ArrayList<>();
    }

    public void addRank(LottoRank rank) {
        ranks.add(rank);
    }

    public int getCount(LottoRank targetRank) {
        int count = 0;
        for (LottoRank rank : ranks) {
            if (rank == targetRank) {
                count++;
            }
        }
        return count;
    }

    public long getTotalPrize() {
        long total = 0;
        for (LottoRank rank : ranks) {
            total += rank.getPrize();
        }
        return total;
    }
}
