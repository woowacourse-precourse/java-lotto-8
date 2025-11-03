package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Lottos purchasedLottos;
    private final WinningLotto winningLotto;
    private final Map<LottoRank, Integer> resultMap = new EnumMap<>(LottoRank.class);

    public Result(Lottos purchasedLottos, WinningLotto winningLotto) {
        this.purchasedLottos = purchasedLottos;
        this.winningLotto = winningLotto;
        calculateResult();
    }

    private void calculateResult() {
        for (Lotto lotto : purchasedLottos.getLottos()) {
            LottoRank rank = winningLotto.match(lotto);
            resultMap.put(rank, resultMap.getOrDefault(rank, 0) + 1);
        }
    }

    public Map<LottoRank, Integer> getResultMap() {
        return resultMap;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = resultMap.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
        return (double) totalPrize / purchaseAmount * 100;
    }

}

