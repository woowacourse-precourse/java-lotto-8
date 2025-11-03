package lotto.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;

public class WinningService {

  // 당첨 번호와 얼마나 일치하는지 개수 세기
  private int countMatchingNumbers(Lotto buyLotto, Lotto winningLotto) {
    return (int) buyLotto.getNumbers().stream()
        .filter(winningLotto.getNumbers()::contains)
        .count();
  }

  // 일치 개수와 보너스 번호로 등수 결정
  private LottoRank calculatedLottoRank(Lotto buyLotto, WinningLotto winningLotto) {
    int matchCount = countMatchingNumbers(buyLotto, winningLotto.getWinningLotto());
    boolean bonusMatch = buyLotto.getNumbers().contains(winningLotto.getBonusNumber());

    return LottoRank.determineRank(matchCount, bonusMatch);
  }

  // 모든 로또의 등수를 계산하고 집계
  public Map<LottoRank, Integer> countWinningPerRank(List<Lotto> buyLottos,
      WinningLotto winningLotto) {
    return buyLottos.stream().map(lotto -> calculatedLottoRank(lotto, winningLotto))
        .collect(Collectors.groupingBy(
            rank -> rank,
            Collectors.reducing(0, e -> 1, Integer::sum)));
  }

  // 수익 계산
  public double calculateProfit(Map<LottoRank, Integer> countWinningPerRank, int purchaseAmount) {
    int totalPrize = countWinningPerRank.entrySet().stream()
        .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue()).sum();

    return (double) totalPrize / purchaseAmount * 100;
  }
}
