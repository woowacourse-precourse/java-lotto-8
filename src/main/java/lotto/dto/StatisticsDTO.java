package lotto.dto;

import java.util.Map;
import lotto.domain.Rank;

public record StatisticsDTO(Map<Rank, Integer> statistics, double profitRate) {
}
