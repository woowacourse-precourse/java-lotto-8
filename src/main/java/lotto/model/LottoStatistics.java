package lotto.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import lotto.enums.WinningRank;

public class LottoStatistics {
    private final long purchase;
    private final Map<WinningRank, Long> winningCount;

    public LottoStatistics(Long purchase) {
        this.purchase = purchase;
        this.winningCount = Arrays.stream(WinningRank.values())
                .collect(Collectors.toMap(rank -> rank, rank -> 0L));
    }

    public void record(WinningRank rank) {
        winningCount.merge(rank, 1L, Long::sum);
    }

    public String calculateYield() {
        long totalPrize = calculateTotalPrize();

        return BigDecimal.valueOf(totalPrize)
                .divide(BigDecimal.valueOf(purchase), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .stripTrailingZeros().toPlainString();
    }

    private Long calculateTotalPrize() {
        return winningCount.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public Map<WinningRank, Long> getWinningCount() {
        return Collections.unmodifiableMap(winningCount);
    }
}
