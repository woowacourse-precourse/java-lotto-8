package lotto;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MatchedResult {

    private final Map<Rank,Long> ranks;

    public MatchedResult(List<Rank> ranks) {
        this.ranks = toMap(ranks);
    }

    public long countRank(Rank rank) {
        return ranks.getOrDefault(rank,0L);
    }

    public long calcPrizeMoney(Rank rank) {
        long count = countRank(rank);
        return count * rank.getPrice();
    }

    public long totalPrizeMoney() {
        long price = 0L;
        for (Rank rank : ranks.keySet()) {
            price += calcPrizeMoney(rank);
        }
        return price;
    }

    public double calcProfitRate(int amount) {
        return totalPrizeMoney() / (double) amount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MatchedResult that = (MatchedResult) o;
        return Objects.equals(ranks, that.ranks);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ranks);
    }

    private Map<Rank, Long> toMap(List<Rank> ranks) {
        return ranks.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
}
