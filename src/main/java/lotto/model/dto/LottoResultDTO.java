package lotto.model.dto;

import lotto.model.Rank;

import java.util.Map;

public record LottoResultDTO(Map<Rank, Long> rankCounts, double profitRate) {

    public LottoResultDTO(Map<Rank, Long> rankCounts, double profitRate) {
        this.rankCounts = Map.copyOf(rankCounts);
        this.profitRate = profitRate;
    }
}