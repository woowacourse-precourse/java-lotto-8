package lotto.domain;

//당첨 결과를 집계하고 수익률 계산
import java.util.EnumMap;
import java.util.Map;

public class Statistics {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
    private final long totalPrize = 0;
    private final long spent = 0;

    public int countOf(Rank r) {
        return counts.getOrDefault(r, 0);
    }

    public double earningsRate() {
        return 0.0;
    }
}