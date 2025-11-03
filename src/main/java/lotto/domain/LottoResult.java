package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> results = new EnumMap<>(Rank.class);
    private double profitRate;

    public LottoResult(Map<Rank, Integer> resultMap, double profitRate) {
        this.results.putAll(resultMap);
        this.profitRate = profitRate;
    }

    public static LottoResult of(List<Lotto> lottos, List<Integer> winnigs, int bonus) { // 이 부분이 어려움
        Map<Rank, Integer> resultMap = new EnumMap<>(Rank.class); // 이 부분도

        for(Rank r : Rank.values()) {
            resultMap.put(r, 0);
        }

        for (Lotto lotto : lottos) {
            int match = lotto.countMatch(winnigs);
            boolean hasBonus = lotto.hasBonus(bonus);
            Rank rank = Rank.valueOf(match, hasBonus); // 이 부분 헷갈림
            resultMap.put(rank, resultMap.get(rank) + 1); // 이것도
        }
        double winningRate = calculateWinningRate(resultMap, lottos.size() * 1000);
        return new LottoResult(resultMap, winningRate);
    }


    public static double calculateWinningRate(Map<Rank, Integer> map, int cost) {
        long totalRate = map.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getReward() * e.getValue())
                .sum();
        return Math.round(((double) totalRate / cost) * 1000) / 10.0;
    }

    public Map<Rank, Integer> getResults() {
        return results;
    }

    public double getProfitRate() {
        return profitRate;
    }
}
