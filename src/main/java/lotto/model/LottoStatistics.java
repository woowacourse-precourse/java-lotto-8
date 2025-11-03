package lotto.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.enums.WinningRank;

public class LottoStatistics {
    private final long purchase;
    private final Map<WinningRank, Long> winningCount;

    public LottoStatistics(Long purchase) {
        this.purchase = purchase;
        List<WinningRank> reversedRanks = new ArrayList<>(Arrays.asList(WinningRank.values()));
        Collections.reverse(reversedRanks);
        this.winningCount = reversedRanks.stream()
                .collect(Collectors.toMap(
                        rank -> rank,
                        rank -> 0L,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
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
