package lotto.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Map;

public class LottoResultCount {

    private final Map<LottoResult, Integer> lottoResultCount;

    public LottoResultCount(Map<LottoResult, Integer> lottoResultCount) {
        this.lottoResultCount = Map.copyOf(lottoResultCount);
    }

    public Map<LottoResult, Integer> getCounts() {
        return this.lottoResultCount;
    }

    public BigDecimal getTotalPrize() {
        return lottoResultCount.entrySet().stream()
                .map(entry -> entry.getKey().getTotalPrize(entry.getValue()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
