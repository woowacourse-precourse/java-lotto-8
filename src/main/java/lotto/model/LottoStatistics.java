package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public class LottoStatistics {
    private final Map<Rank, Integer> rankNumCount = new EnumMap<>(Rank.class);//....EnumMap

    public void add(Rank rankNum) {
        rankNumCount.put(rankNum, rankNumCount.getOrDefault(rankNum,0) + 1); //getOrDefault?
    } //수익률 계산. rank별 당첨된 로또 개수
    public int getCount(Rank rankNum) {
        return rankNumCount.get(rankNum);
    }

    public double calculate(LottoStatistics lottoStatistics, int purchaseAmount) {
        double totalLottoPrice = 0;
        for (Rank rank : rankNumCount.keySet()) {
            totalLottoPrice += rankNumCount.get(rank)* rank.getPrize();
        }
        return (double) totalLottoPrice / purchaseAmount *100;
    }
}
