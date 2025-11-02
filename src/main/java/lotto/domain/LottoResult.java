package lotto.domain;

import java.util.Map;

public class LottoResult {

    private final Map<Integer, Integer> results;
    private final Double winningRate;

    private LottoResult(Map<Integer, Integer> results, Double winningRate) {
        this.results = results;
        this.winningRate = winningRate;
    }

    public static LottoResult from(Map<Integer, Integer> results, Double winningRate) {
        return new LottoResult(results, winningRate);
    }

    public Map<Integer, Integer> getResults() {
        return results;
    }

    public int getResult(Integer key) {
        return results.get(key);
    }

    public Double getWinningRate() {
        return winningRate;
    }
}
