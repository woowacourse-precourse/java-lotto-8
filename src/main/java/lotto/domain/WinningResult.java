package lotto.domain;

import java.util.HashMap;
import java.util.Map;

public class WinningResult {
    private final Map<WinningGrade, Integer> results;

    public WinningResult() {
        this.results = new HashMap<>();
        initializeResults();
    }

    private void initializeResults() {
        for (WinningGrade grade : WinningGrade.values()) {
            addInitialGrade(grade);
        }
    }

    private void addInitialGrade(WinningGrade grade) {
        if (grade != WinningGrade.NONE) {
            results.put(grade, 0);
        }
    }

    public void addWinning(WinningGrade grade) {
        if (grade == WinningGrade.NONE) {
            return;
        }
        results.put(grade, results.getOrDefault(grade, 0) + 1);
    }

    public int getCount(WinningGrade grade) {
        return results.getOrDefault(grade, 0);
    }

    public long calculateTotalPrize() {
        long totalPrize = 0;
        for (WinningGrade grade : results.keySet()) {
            totalPrize += calculateGradePrize(grade);
        }
        return totalPrize;
    }

    private long calculateGradePrize(WinningGrade grade) {
        return (long) results.get(grade) * grade.getPrize();
    }

    public Map<WinningGrade, Integer> getResults() {
        return new HashMap<>(results);
    }
}
