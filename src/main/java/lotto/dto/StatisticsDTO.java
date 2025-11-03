package lotto.dto;

import lotto.domain.Rank;

import java.util.Map;

public record StatisticsDTO(Map<Rank, Integer> results, double roi) {
}
