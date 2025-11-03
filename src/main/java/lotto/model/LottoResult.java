package lotto.model;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class LottoResult {
    private final Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);

    public LottoResult(Map<LottoRank, Integer> initial) {
        for (LottoRank r : LottoRank.values()) {
            counts.put(r, initial.getOrDefault(r, 0));
        }
    }

    public Map<LottoRank, Integer> counts() {
        return Collections.unmodifiableMap(counts);
    }

    public int countOf(LottoRank r) {
        return counts.getOrDefault(r, 0);
    }
}
