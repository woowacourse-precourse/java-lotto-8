package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);

    public LottoResult() {
        for (LottoRank r : LottoRank.values()) counts.put(r, 0);
    }

    public void add(LottoRank rank) {
        counts.put(rank, counts.get(rank) + 1);
    }

    public int getCount(LottoRank rank) {
        return counts.get(rank);
    }

    public Map<LottoRank, Integer> asMap() {
        return counts;
    }

    public long totalPrize() {
        long sum = 0;
        for (Map.Entry<LottoRank, Integer> e : counts.entrySet()) {
            sum += (long) e.getKey().getPrize() * e.getValue();
        }
        return sum;
    }

    public String toSummaryLines() {
        StringBuilder sb = new StringBuilder();
        sb.append("3개 일치 (5,000원) - ").append(getCount(LottoRank.FIFTH)).append("개\n");
        sb.append("4개 일치 (50,000원) - ").append(getCount(LottoRank.FOURTH)).append("개\n");
        sb.append("5개 일치 (1,500,000원) - ").append(getCount(LottoRank.THIRD)).append("개\n");
        sb.append("5개 일치, 보너스 볼 일치 (30,000,000원) - ").append(getCount(LottoRank.SECOND)).append("개\n");
        sb.append("6개 일치 (2,000,000,000원) - ").append(getCount(LottoRank.FIRST)).append("개");
        return sb.toString();
    }
}