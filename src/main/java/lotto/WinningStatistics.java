package lotto;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

import lotto.constants.ErrorMessages;

public class WinningStatistics {
  private static final int MIN_PURCHASE_AMOUNT = 1000;
  private static final int MAX_PURCHASE_AMOUNT = 20000;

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
    if (purchaseAmount < MIN_PURCHASE_AMOUNT || purchaseAmount > MAX_PURCHASE_AMOUNT) {
      throw new IllegalArgumentException(ErrorMessages.INVALID_STATISTICS_AMOUNT_RANGE);
    }
  }

  private void checkPurchaseAmountUnit(long purchaseAmount) {
    if (purchaseAmount % LottoMachine.LOTTO_PRICE != 0) {
      throw new IllegalArgumentException(ErrorMessages.INVALID_STATISTICS_AMOUNT_UNIT);
    }
  }
}