package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class Counter {
    private static final Map<LottoResult, Integer> counts = new EnumMap<>(LottoResult.class);
    private static final Counter INSTANCE = new Counter();

    public static Counter getInstance() {
        return INSTANCE;
    }

    private Counter() {
        for (LottoResult result : LottoResult.values()) {
            counts.put(result, 0);
        }
    }

    public void increment(LottoResult result) {
        counts.put(result, counts.get(result) + 1);
    }

    public int getCount(LottoResult result) {
        return counts.get(result);
    }
}