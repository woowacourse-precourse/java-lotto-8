package lotto.dto;

import java.util.Map;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public record LottoStatusDto(Map<Rank, Integer> statistics, double profitRate) {

    public static LottoStatusDto from(LottoResult result, LottoPurchaseAmount amount) {
        return new LottoStatusDto(
                result.getStatistics(),
                result.calculateProfitRate(amount)
        );
    }
}