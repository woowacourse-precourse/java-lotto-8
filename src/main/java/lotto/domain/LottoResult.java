package lotto.domain;

import java.util.Map;
import java.util.stream.Collectors;

public class LottoResult {

    private final Map<LottoPrize, Integer> results;
    private final Double winningRate;

    private LottoResult(Map<LottoPrize, Integer> results, Double winningRate) {
        this.results = results;
        this.winningRate = winningRate;
    }

    public static LottoResult from(Map<LottoPrize, Integer> results, Double winningRate) {
        return new LottoResult(results, winningRate);
    }

    public int getResult(LottoPrize key) {
        return results.get(key);
    }

    public Double getWinningRate() {
        return winningRate;
    }

    public String toString() {

        return results.entrySet()
                .stream()
                .map(entry -> entry.getKey().getMessage() + " - " + entry.getValue() + "개")
                .collect(Collectors.joining("\n"))
                + "\n총 수익률은 " + winningRate + "%입니다.";
    }
}
