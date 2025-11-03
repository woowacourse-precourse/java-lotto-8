package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoStore;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoService {
    private static final int LOTTO_PRICE = 1_000;

    public List<Lotto> buyLottos(int purchaseAmount) {
        int count = purchaseAmount / LOTTO_PRICE;

        return LottoStore.buyAuto(count);
    }

    public Map<Rank, Integer> calculateResults(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.match(lotto);
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        }

        return results;
    }

    public double calculateProfitRate(Map<Rank, Integer> results, int purchaseAmount) {
        long totalPrize = results.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();

        return ((double) totalPrize / purchaseAmount) * 100;
    }
}
