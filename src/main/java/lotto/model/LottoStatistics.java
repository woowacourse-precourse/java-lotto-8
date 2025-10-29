package lotto.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import lotto.enums.WinningRank;

public class LottoStatistics {
    private Map<WinningRank, Long> winningCount = new HashMap<>();

    public LottoStatistics(Map<WinningRank, Long> winningCount) {
        this.winningCount = winningCount;
    }

    public String calculateYield(Long purchase) {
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
}
