package lotto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    private static final int LOTTO_PRICE = 1000;

    public List<Lotto> buyLottos(int purchasePrice) {
        int count = purchasePrice / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(Lotto.makeLotto());
        }
        return lottos;
    }

    public Map<Rank, Integer> getResult(List<Lotto> lottos, Lotto winner, int bonusNumber) {
        Map<Rank, Integer> resultMap = initResultMap();

        for (Lotto lotto : lottos) {
            int matchCount = (int) lotto.getNumbers().stream()
                    .filter(winner.getNumbers()::contains)
                    .count();

            boolean hasBonus = lotto.getNumbers().contains(bonusNumber);

            Rank rank = determineRank(matchCount, hasBonus);
            if (rank != null) resultMap.put(rank, resultMap.get(rank) + 1);
        }
        return resultMap;
    }

    public double calculateYield(Map<Rank, Integer> results, int purchasePrice) {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += (long)results.get(rank) * rank.getPrize();
        }
        return ((double)totalPrize / purchasePrice) * 100.0;
    }

    private Rank determineRank(int matchCount, boolean hasBonus) {
        if (isFirst(matchCount) != null) return isFirst(matchCount);
        if (isSecond(matchCount, hasBonus) != null) return isSecond(matchCount, hasBonus);
        if (isThird(matchCount) != null) return isThird(matchCount);
        if (isFourth(matchCount) != null) return isFourth(matchCount);
        if (isFifth(matchCount) != null) return isFifth(matchCount);
        return null;
    }

    private Rank isFirst(int matchCount) {
        if (matchCount == 6) {
            return Rank.FIRST;
        }
        return null;
    }

    private Rank isSecond(int matchCount, boolean hasBonus) {
        if (matchCount == 5 && hasBonus) {
            return Rank.SECOND;
        }
        return null;
    }

    private Rank isThird(int matchCount) {
        if (matchCount == 5) {
            return Rank.THIRD;
        }
        return null;
    }

    private Rank isFourth(int matchCount) {
        if (matchCount == 4) {
            return Rank.FOURTH;
        }
        return null;
    }

    private Rank isFifth(int matchCount) {
        if (matchCount == 3) {
            return Rank.FIFTH;
        }
        return null;
    }

    private Map<Rank, Integer> initResultMap() {
        Map<Rank, Integer> resultMap = new HashMap<>();
        for (Rank rank : Rank.values()) {
            resultMap.put(rank, 0);
        }
        return resultMap;
    }
}
