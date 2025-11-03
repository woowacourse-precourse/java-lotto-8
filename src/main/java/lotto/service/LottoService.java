package lotto.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoService {
    private final LottoMachine lottoMachine = new LottoMachine();

    private List<Lotto> issuedLottos = new ArrayList<>();

    public List<Lotto> issueLottos(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / 1000;
        issuedLottos = lottoMachine.generateLottos(count);
        return issuedLottos;
    }

    private void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public List<Rank> calculateResults(WinningLotto winningLotto) {
        List<Rank> results = new ArrayList<>();
        for (Lotto lotto : issuedLottos) {
            int matchCount = (int) lotto.getNumbers().stream()
                    .filter(winningLotto.getNumbers()::contains)
                    .count();
            boolean bonusMatch = lotto.getNumbers().contains(winningLotto.getBonusNumber());
            results.add(Rank.valueOf(matchCount, bonusMatch));
        }
        return results;
    }

    public Map<Rank, Integer> calculateStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = new HashMap<>();

        for (Lotto lotto : issuedLottos) {
            int matchCount = (int) lotto.getNumbers().stream()
                    .filter(winningLotto.getNumbers()::contains)
                    .count();
            boolean bonusMatch = lotto.getNumbers().contains(winningLotto.getBonusNumber());

            Rank rank = Rank.valueOf(matchCount, bonusMatch);
            statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
        }

        return statistics;
    }

    public double calculateYield(Map<Rank, Integer> statistics, int purchaseAmount) {
        long totalPrize = statistics.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
        return ((double) totalPrize / purchaseAmount) * 100;
    }

    public void setIssuedLottos(List<Lotto> issuedLottos) {
        this.issuedLottos = issuedLottos;
    }
}
