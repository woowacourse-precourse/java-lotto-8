package lotto.dto;

import java.util.Map;
import lotto.service.resultcalculator.LottoRank;

public record LottoResult(
        Map<LottoRank, Integer> rankingCounts,
        double rateOfReturn
) {
}
