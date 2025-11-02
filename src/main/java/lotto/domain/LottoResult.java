package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> result;
    private final int purchaseAmount;

    public LottoResult(Lottos lottos, WinningLotto winningLotto, int purchaseAmount) {
        this.result = calculateResult(lottos, winningLotto);
        this.purchaseAmount = purchaseAmount;
    }

    private Map<Rank, Integer> calculateResult(Lottos lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCount = initializeRankCount();

        for (Lotto lotto : lottos.getLottos()) {
            Rank rank = winningLotto.match(lotto);
            rankCount.put(rank, rankCount.get(rank) + 1);
        }

        return rankCount;
    }

    private Map<Rank, Integer> initializeRankCount() {
        Map<Rank, Integer> rankCount = new EnumMap<>(Rank.class);

        for (Rank rank : Rank.values()) {
            rankCount.put(rank, 0);
        }

        return rankCount;
    }
}