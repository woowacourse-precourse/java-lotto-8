package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.dto.PrizeStatistic;

public class LottoResult {

    private final Map<Prize, Integer> prizeCount;

    public LottoResult() {
        this.prizeCount = new EnumMap<>(Prize.class);
        initializePrizeCount();
    }

    private void initializePrizeCount() {
        for (Prize prize : Prize.values()) {
            if (prize.isWinning()) {
                prizeCount.put(prize, 0);
            }
        }
    }

    public void addPrize(Prize prize) {
        if (prize.isWinning()) {
            prizeCount.put(prize, prizeCount.get(prize) + 1);
        }
    }

    public int getCount(Prize prize) {
        return prizeCount.getOrDefault(prize, 0);
    }

    public List<PrizeStatistic> getPrizeStatistic() {
        List<Prize> prizes = Prize.getDisplayOrder();

        return prizes.stream()
              .map(prize -> new PrizeStatistic(prize, getCount(prize)))
              .toList();
    }

    public double calculateProfitRate(PurchaseAmount purchaseAmount) {
        return (double) calculateTotalPrize() / purchaseAmount.getPurchaseAmount() * 100;
    }

    public int calculateTotalPrize() {
        return prizeCount.entrySet().stream()
                  .mapToInt(entry -> entry.getKey().getPrizeAmount() * entry.getValue())
                  .sum();
    }
}
