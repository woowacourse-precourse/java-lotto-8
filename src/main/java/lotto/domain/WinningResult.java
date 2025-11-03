package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class WinningResult {

    private static final int MIN_RANK_COUNT = 0;
    private static final int DEFAULT_RANK_COUNT = 0;
    private final Map<Rank, Integer> ranks;

    public WinningResult(Map<Rank, Integer> ranks) {
        validateCount(ranks);
        this.ranks = new EnumMap<>(ranks);
        addAbsentRank();
    }

    public int getRankCount(Rank rank) {
        Integer count = ranks.get(rank);
        if (count == null) {
            return 0;
        }

        return count;
    }

    public double calculateRateOfReturn(Money investment) {
        double sum = 0.0D;

        for (Map.Entry<Rank, Integer> entry : ranks.entrySet()) {
            Rank rank = entry.getKey();
            int count = entry.getValue();
            int reward = rank.getReward();
            sum += reward * count;
        }

        return sum / investment.won();
    }


    private void validateCount(Map<Rank, Integer> ranks) {
        for (Map.Entry<Rank, Integer> entry : ranks.entrySet()) {
            if (entry.getValue() < MIN_RANK_COUNT) {
                throw new IllegalArgumentException(String.format("등수 갯수는 %d개 이상입니다.", MIN_RANK_COUNT));
            }
        }
    }

    private void addAbsentRank() {
        for (Rank rank : Rank.values()) {
            if (!ranks.containsKey(rank)) {
                ranks.put(rank, DEFAULT_RANK_COUNT);
            }
        }
    }
}
