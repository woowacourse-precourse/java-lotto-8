package lotto.dto;

import java.util.Map;
import lotto.domain.Rank;
import lotto.domain.RankStatistics;

public record StatisticsResult(
        Map<Rank, Integer> matchingCounts,
        double profit
) {
    public static StatisticsResult from(RankStatistics rankStatistics, double profit) {
        Map<Rank, Integer> statistics = rankStatistics.getStatistics();
        return new StatisticsResult(statistics, profit);
    }

    public StatisticsResult {
        matchingCounts = Map.copyOf(matchingCounts);
    }
}
