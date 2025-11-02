package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoMatcher {

    public static Rank match(Lotto lotto, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        int matchCount = lotto.countMatches(winningNumbers.numbers());
        boolean hasBonus = lotto.contains(bonusNumber.value());
        return Rank.of(matchCount, hasBonus);
    }

    // 각 등수의 개수를 계산
    public static Map<Rank, Integer> calculateResults(List<Lotto> lottos, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        Map<Rank, Integer> rankCounts = initializeRankCounts();
        for (Lotto lotto : lottos) {
            Rank rank = match(lotto, winningNumbers, bonusNumber);
            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }
        return rankCounts;
    }

    private static Map<Rank, Integer> initializeRankCounts() {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            rankCounts.put(rank, 0);
        }
        return rankCounts;
    }

    public static int countByRank(Map<Rank, Integer> rankCounts, Rank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    // 총액을 계산
    public static long calculateTotalPrize(Map<Rank, Integer> rankCounts) {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += rank.prize() * rankCounts.get(rank);
        }
        return totalPrize;
    }
}
