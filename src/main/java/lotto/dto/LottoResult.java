package lotto.dto;

import lotto.domain.Rank;

import java.util.Map;

public record LottoResult(
        Map<Rank, Integer> earnedRanks, //value는 당첨 횟수
        double profitRate
) {
}
