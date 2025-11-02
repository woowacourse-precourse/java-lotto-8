package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    Map<LottoRank, Integer> lottoPouch;

    public LottoResult(Map<LottoRank, Integer> lottoPouch) {
        this.lottoPouch = lottoPouch;
    }

    public double revenue(int amount){
        return (double) getTotalPrize() / amount * 100;
    }

    public Map<LottoRank, Integer> removeNone() {
        Map<LottoRank, Integer> copy = new EnumMap<>(LottoRank.class);
        copy.putAll(lottoPouch);
        copy.remove(LottoRank.NONE);
        return copy;
    }

    private long getTotalPrize(){
        long totalPrize = 0;
        for (Map.Entry<LottoRank, Integer> entry : removeNone().entrySet()) {
            totalPrize += (long) entry.getKey().getPrize() * entry.getValue();
        }

        return totalPrize;
    }
}
