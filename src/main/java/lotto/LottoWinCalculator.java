package lotto;

import java.util.EnumMap;
import java.util.List;

public class LottoWinCalculator {

    public EnumMap<Rank, Integer> calculateStatistics(List<Lotto> purchasedLottos, Lotto winning, int bonus) {
        EnumMap<Rank, Integer> stats = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            stats.put(r, 0);
        }
        for (Lotto lotto : purchasedLottos) {
            Rank rank = evaluateRank(lotto, winning, bonus);
            stats.put(rank, stats.get(rank) + 1);
        }
        return stats;
    }

    private Rank evaluateRank(Lotto lotto, Lotto winning, int bonus) {
        int matchCount = lotto.countMatch(winning);
        boolean bonusMatched = lotto.contains(bonus);
        return Rank.from(matchCount, bonusMatched);
    }

}
