package lotto.service;

import java.util.HashMap;
import java.util.Map;

public class WinningResult {

    private final Map<String, Integer> winningResult = new HashMap<>();

    public void init() {
        for (WinningRank value : WinningRank.values()) {
            winningResult.put(value.name(), 0);
        }
    }

    public void addWinning(String name) {
        winningResult.put(name, winningResult.getOrDefault(name, 0) + 1);
    }


    public void printResult() {

        for (String s : winningResult.keySet()) {
            WinningRank winningRank = WinningRank.valueOf(s);
            System.out.println(winningRank.getMessage() + winningResult.get(s) + "개");
        }
    }

    public int getWinningAmount() {
        return winningResult.keySet()
                .stream()
                .filter(i -> winningResult.get(i) != 0)
                .mapToInt(i -> WinningRank.valueOf(i).getPrice())
                .sum();
    }

    public int totalWinning() {
        return winningResult.values().stream()
                .mapToInt(i -> i)
                .sum();
    }

    public Integer getWinningCount(String winningRank) {
        return winningResult.get(winningRank);
    }
}
