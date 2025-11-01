package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    public Map<Rank, Integer> getResult(List<Lotto> lottos, Lotto winner, int bonusNumber) {
        Map<Rank, Integer> resultMap = new HashMap<>();
        for (Rank rank : Rank.values()) {
            resultMap.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            int matchCount = (int) lotto.getNumbers().stream()
                    .filter(winner.getNumbers()::contains)
                    .count();

            boolean hasBonus = false;
            if (lotto.getNumbers().contains(bonusNumber)) {
                hasBonus = true;
                matchCount++;
            }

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
        Rank rank = isFirst(matchCount, hasBonus);
        if (rank != null) return rank;

        rank = isSecond(matchCount, hasBonus);
        if (rank != null) return rank;

        rank = isThird(matchCount, hasBonus);
        if (rank != null) return rank;

        rank = isFourth(matchCount, hasBonus);
        if (rank != null) return rank;

        rank = isFifth(matchCount, hasBonus);
        if (rank != null) return rank;

        return null;
    }

    private Rank isFirst(int matchCount, boolean hasBonus) {
        if (matchCount == 6 && !hasBonus) {
            return Rank.FIRST;
        }
        return null;
    }

    private Rank isSecond(int matchCount, boolean hasBonus) {
        if (matchCount == 6 && hasBonus) {
            return Rank.SECOND;
        }
        return null;
    }

    private Rank isThird(int matchCount, boolean hasBonus) {
        if (matchCount == 5 && !hasBonus) {
            return Rank.THIRD;
        }
        return null;
    }

    private Rank isFourth(int matchCount, boolean hasBonus) {
        if (matchCount == 4) {
            return Rank.FOURTH;
        }
        return null;
    }

    private Rank isFifth(int matchCount, boolean hasBonus) {
        if (matchCount == 3) {
            return Rank.FIFTH;
        }
        return null;
    }
}
