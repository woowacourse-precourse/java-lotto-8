package lotto.domain;

import java.util.EnumMap;
import java.util.List;

public class LottoResults {

    private final List<LottoRank> lottoRanks;

    public LottoResults(List<LottoRank> lottoRanks) {
        this.lottoRanks = lottoRanks;
    }

    public EnumMap<LottoRank, Integer> countByRank() {
        EnumMap<LottoRank, Integer> results = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : lottoRanks) {
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        }
        return results;
    }

    public long totalPrice() {
        return lottoRanks.stream()
                .mapToLong(LottoRank::getPrice)
                .sum();
    }
}
