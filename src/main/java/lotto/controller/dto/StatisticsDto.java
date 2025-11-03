package lotto.controller.dto;

import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import lotto.domain.Rank;
import lotto.domain.Statistics;

public record StatisticsDto(Map<Rank, Integer> rankCounts, String profitRate) {

    public static StatisticsDto from(Statistics statistics) {
        Map<Rank, Integer> winningResults = statistics.getRankCounts().entrySet().stream()
                .filter(entry -> entry.getKey() != Rank.MISS)
                .collect(Collectors.toMap(
                        Entry::getKey,
                        Entry::getValue,
                        (v1, v2) -> v1,
                        () -> new EnumMap<>(Rank.class)
                ));

        String formattedProfitRate = String.format("%,.1f%%", statistics.getProfitRate());

        return new StatisticsDto(winningResults, formattedProfitRate);
    }
}
