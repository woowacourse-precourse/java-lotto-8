package lotto.domain.winning;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class WinningResult {

    private final Integer purchaseAmount;
    private final Map<WinningRank, Long> result;

    public WinningResult(Integer purchaseAmount, Map<WinningRank, Long> result) {
        this.purchaseAmount = purchaseAmount;
        this.result = result;
    }

    private Double getRateOfReturn() {
        Long totalPrizeMoney = getTotalPrizeMoney(result);
        return totalPrizeMoney.doubleValue() / purchaseAmount * 100;
    }

    private Long getTotalPrizeMoney(Map<WinningRank, Long> winningResult) {
        return winningResult.keySet().stream()
                .mapToLong(rank -> rank.getPrizeMoney() * winningResult.get(rank))
                .sum();
    }

    @Override
    public String toString() {
        DecimalFormat rateFormatter = new DecimalFormat("###.#");
        StringBuilder sb = new StringBuilder();

        List<WinningRank> ranks = WinningRank.getPrintableRanks();
        for (WinningRank rank : ranks) {
            Long count = result.getOrDefault(rank, 0L);
            sb.append(rank).append(" - ").append(count).append("개\n");
        }

        sb.append("총 수익률은 ").append(rateFormatter.format(getRateOfReturn())).append("%입니다.");
        return sb.toString();
    }
}
