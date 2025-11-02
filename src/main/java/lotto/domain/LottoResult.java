package lotto.domain;

import java.util.Map;
import java.util.stream.Collectors;

public class LottoResult {

    private static final Map<Integer, String> RESULT_MESSAGE = Map.of(
            5_000, "3개 일치 (5,000원)",
            50_000, "4개 일치 (50,000원)",
            1_500_000, "5개 일치 (1,500,000원)",
            30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)",
            2_000_000_000, "6개 일치 (2,000,000,000원)"
    );

    private final Map<Integer, Integer> results;
    private final Double winningRate;

    private LottoResult(Map<Integer, Integer> results, Double winningRate) {
        this.results = results;
        this.winningRate = winningRate;
    }

    public static LottoResult from(Map<Integer, Integer> results, Double winningRate) {
        return new LottoResult(results, winningRate);
    }

    public int getResult(Integer key) {
        return results.get(key);
    }

    public Double getWinningRate() {
        return winningRate;
    }

    public String toString() {

        return results.entrySet()
                .stream()
                .map(entry -> RESULT_MESSAGE.get(entry.getKey()) + " - " + entry.getValue() + "개")
                .collect(Collectors.joining("\n"))
                + "\n총 수익률은 " + winningRate + "%입니다.";
    }
}
