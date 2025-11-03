package lotto.global.dto;

import java.util.Map;
import lotto.domain.Rank;

public record RankResultDto(Map<Rank, Integer> rankResults, double profitRate) {
}
