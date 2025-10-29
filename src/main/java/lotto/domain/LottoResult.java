package lotto.domain;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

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

    public Map<Prize, Integer> getPrizeCount() {
        return prizeCount;
    }

    public int getCount(Prize prize) {
        return prizeCount.get(prize);
    }

    public int calculateTotalPrize() {
        return prizeCount.entrySet().stream()
                  .mapToInt(entry -> entry.getKey().getPrizeAmount() * entry.getValue())
                  .sum();
    }
}
