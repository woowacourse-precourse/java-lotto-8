package lotto.lotto.entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoWinningDetails {
    private static final List<LottoResult> displayOrder = List.of(
            LottoResult.FIFTH,
            LottoResult.FOURTH,
            LottoResult.THIRD,
            LottoResult.SECOND,
            LottoResult.FIRST
    );

    private final Map<LottoResult, Integer> details;

    private LottoWinningDetails(List<LottoResult> results) {
        details = countDetails(List.copyOf(results));
    }

    public static LottoWinningDetails of(List<LottoResult> results) {
        return new LottoWinningDetails(results);
    }

    private Map<LottoResult, Integer> makeDetails() {
        Map<LottoResult, Integer> details = new HashMap<>();
        details.put(LottoResult.FIFTH, 0);
        details.put(LottoResult.FOURTH, 0);
        details.put(LottoResult.THIRD, 0);
        details.put(LottoResult.SECOND, 0);
        details.put(LottoResult.FIRST, 0);
        return details;
    }

    private Map<LottoResult, Integer> countDetails(List<LottoResult> results) {
        Map<LottoResult, Integer> details = makeDetails();

        for (LottoResult result : results) {
            details.computeIfPresent(result, (key, count) -> count + 1);
        }

        return details;
    }

    public Money calculateProfit() {
        Money sum = Money.zero();

        for (Map.Entry<LottoResult, Integer> entry : details.entrySet()) {
            sum = sum.add(calculatePrize(entry.getKey(), entry.getValue()));
        }

        return sum;
    }

    private Money calculatePrize(LottoResult result, int multiplier) {
        Money prize = result.getPrize();
        return prize.multiply(multiplier);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (LottoResult result : displayOrder) {
            int count = details.get(result);
            int correctCount = result.getCorrectCount();
            String description = result.getDescription(correctCount);
            sb.append(String.format("%s - %d개\n", description, count));
        }

        return sb.toString();
    }
}
