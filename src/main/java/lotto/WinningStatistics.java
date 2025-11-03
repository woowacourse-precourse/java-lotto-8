package lotto;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class WinningStatistics {
  private final Map<Rank, Integer> results;
  private final long purchaseAmount;

  public WinningStatistics(long purchaseAmount) {
    validatePurchaseAmount(purchaseAmount);

    this.purchaseAmount = purchaseAmount;
    this.results = new EnumMap<>(Rank.class);
    initResults();
  }

  public void add(Rank rank) {
    results.put(rank, results.get(rank) + 1);

  }

  public long getTotalPrize() {
    return results.entrySet().stream()
        .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
        .sum();
  }

  public double getProfitRate() {
    return ((double) getTotalPrize() / purchaseAmount) * 100.0;
  }

  public Map<Rank, Integer> getResults() {
    return Collections.unmodifiableMap(results);
  }

  private void initResults() {
    Arrays.stream(Rank.values()).forEach(rank -> results.put(rank, 0));
  }

  private void validatePurchaseAmount(long purchaseAmount) {
    checkPurchaseAmountRange(purchaseAmount);
    checkPurchaseAmountUnit(purchaseAmount);
  }

  private void checkPurchaseAmountRange(long purchaseAmount) {
    if (purchaseAmount < 1000 || purchaseAmount > 20000) {
      throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상 20,000원 이하여야 합니다.");
    }
  }

  private void checkPurchaseAmountUnit(long purchaseAmount) {
    if (purchaseAmount % 1000 != 0) {
      throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }
  }
}