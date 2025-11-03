package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public class LottoStatistics {
    private final Map<Rank, Integer> rankNumCount = new EnumMap<>(Rank.class);//....EnumMap
    //초기화해줘야함!!!!!!!!
    public LottoStatistics() {
        for (Rank rank : Rank.values()) {
            rankNumCount.put(rank, 0);
        }
    }

    public void add(Rank rankNum) {
        rankNumCount.put(rankNum, rankNumCount.get(rankNum) + 1); //getOrDefault?
    } //수익률 계산. rank별 당첨된 로또 개수
    public int getCount(Rank rankNum) {
        return rankNumCount.get(rankNum);
    }

    public double calculate(int purchaseAmount) {

        double totalLottoPrice = 0;
        for (Rank rank : rankNumCount.keySet()) {
            totalLottoPrice += rankNumCount.get(rank)* rank.getPrize();
        }
        return (double) totalLottoPrice /purchaseAmount *100;
    }
}
