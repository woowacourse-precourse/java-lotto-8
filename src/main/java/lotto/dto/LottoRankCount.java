package lotto.dto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Rank;

public class LottoRankCount {
    private final int matchCount;
    private final boolean hasBonus;
    private final int prize;
    private final int count;

    public LottoRankCount(int matchCount, boolean hasBonus, int prize, int count) {
        this.matchCount = matchCount;
        this.hasBonus = hasBonus;
        this.prize = prize;
        this.count = count;
    }

    public static List<LottoRankCount> from(Map<Rank, Integer> rankCounts) {
        return Rank.getWinningRanks().stream()
                .map(rank -> new LottoRankCount(
                        rank.getMatchCount(),
                        rank.hasBonus(),
                        rank.getPrize(),
                        rankCounts.getOrDefault(rank, 0)
                ))
                .collect(Collectors.toList());
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean hasBonus() {
        return hasBonus;
    }

    public int getPrize() {
        return prize;
    }

    public int getCount() {
        return count;
    }
}
