package lotto.model;

import java.util.Map;

public class WinResult {
    private final Map<LottoRank, Integer> winResults;
    private final int amount;

    public WinResult(Map<LottoRank, Integer> winResults, int amount) {
        this.winResults = winResults;
        this.amount = amount;
    }

    public double winRate() {
        int total = 0;
        for (LottoRank rank : winResults.keySet()) {
            int count = winResults.get(rank);
            int price = rank.getWinPirce();
            total += price * count;
        }
        return (double) total / amount * 100;
    }

    public Map<LottoRank, Integer> getWinResults() {
        return winResults;
    }
}
