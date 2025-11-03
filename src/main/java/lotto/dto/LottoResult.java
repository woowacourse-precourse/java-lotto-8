package lotto.dto;

import lotto.constants.LottoRank;

import java.math.BigDecimal;
import java.util.Map;

public record LottoResult(
    Map<LottoRank, Integer> lottoRankMatchResult,
    BigDecimal returnRate
) {
}
