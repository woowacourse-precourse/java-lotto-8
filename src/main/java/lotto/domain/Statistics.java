package lotto.domain;

import lotto.Lotto;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Statistics {

    private final Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);

    public Statistics() {
        for (Rank rank : Rank.values()) {
            rankCounts.put(rank, 0);
        }
    }

    // 로또 리스트와 당첨 정보로 통계 계산
    public void count(List<Lotto> lottos, WinningNumbers winningNumbers) {
        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.compareWith(lotto); // 당첨 비교
            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }
    }



    public double getProfitRate(int purchaseAmount) {
        long totalPrize = 0L;
        for (Rank rank : Rank.values()) {
            totalPrize += (long) rank.getPrize() * rankCounts.get(rank);
        }
        double rate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(rate * 10) / 10.0;
    }

    public Map<Rank, Integer> getRankCounts() {
        return Collections.unmodifiableMap(rankCounts);
    }
}