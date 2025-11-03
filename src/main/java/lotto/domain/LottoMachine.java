package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.Lotto;

public class LottoMachine {
  private static final int LOTTO_NUMBER_START = 1;
  private static final int LOTTO_NUMBER_END = 45;
  private static final int LOTTO_NUMBER_COUNT = 6;

  public List<Lotto> generateLottos(int count) {
    List<Lotto> lottos = new ArrayList<>();
    for (int i = 0; i < count; i++) {
      lottos.add(generateLotto());
    }
    return lottos;
  }

  private Lotto generateLotto() {
    List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
        LOTTO_NUMBER_START, LOTTO_NUMBER_END, LOTTO_NUMBER_COUNT);
    return new Lotto(numbers);
  }

  public Map<Rank, Integer> calculateWinningStatistics(List<Lotto> lottos, WinningNumbers winningNumbers) {
    Map<Rank, Integer> statistics = initializeStatistics();

    for (Lotto lotto : lottos) {
      Rank rank = winningNumbers.match(lotto);
      updateStatistics(statistics, rank);
    }

    return statistics;
  }

  private Map<Rank, Integer> initializeStatistics() {
    Map<Rank, Integer> statistics = new HashMap<>();
    statistics.put(Rank.FIRST, 0);
    statistics.put(Rank.SECOND, 0);
    statistics.put(Rank.THIRD, 0);
    statistics.put(Rank.FOURTH, 0);
    statistics.put(Rank.FIFTH, 0);
    return statistics;
  }

  private void updateStatistics(Map<Rank, Integer> statistics, Rank rank) {
    if (rank != Rank.MISS) {
      statistics.put(rank, statistics.get(rank) + 1);
    }
  }

  public double calculateReturnRate(Map<Rank, Integer> statistics, int purchaseAmount) {
    int totalPrize = calculateTotalPrize(statistics);
    double returnRate = (double) totalPrize / purchaseAmount * 100;
    return roundToFirstDecimal(returnRate);
  }

  private int calculateTotalPrize(Map<Rank, Integer> statistics) {
    int totalPrize = 0;
    for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
      Rank rank = entry.getKey();
      int count = entry.getValue();
      totalPrize += rank.getPrize() * count;
    }
    return totalPrize;
  }

  private double roundToFirstDecimal(double value) {
    return Math.round(value * 10) / 10.0;
  }
}