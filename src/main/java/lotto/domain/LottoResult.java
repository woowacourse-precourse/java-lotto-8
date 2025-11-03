package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private Map<Prize, Integer> lottoResult;

    public LottoResult(Map<Prize, Integer> lottoResult) {
        this.lottoResult = new HashMap<>(lottoResult);
        for(Prize prize : Prize.values()) {
            if(!lottoResult.containsKey(prize)) {
                this.lottoResult.put(prize, 0);
            }
        }
    }

    public double calculateEarningsRate(PayAmount payAmount) {
        double sum = 0;
        for (Map.Entry<Prize, Integer> entry: lottoResult.entrySet()) {
            sum += entry.getKey().getPrize() * entry.getValue();
        }
        return sum / payAmount.value() * 100;
    }

    public Integer getValue(Prize prize) {
        return lottoResult.get(prize);
    }
}