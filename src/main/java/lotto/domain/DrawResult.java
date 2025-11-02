package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class DrawResult {
    private final Map<WinningRules, Integer> drawResultMap;

    private DrawResult(Map<WinningRules, Integer> drawResultMap) {
        this.drawResultMap = new EnumMap<>(drawResultMap);
    }

    public static DrawResult create() {
        Map<WinningRules, Integer> drawResultMap = new EnumMap<>(WinningRules.class);
        for (WinningRules rule : WinningRules.values()) {
            drawResultMap.put(rule, 0);
        }
        return new DrawResult(drawResultMap);
    }

    public void addWinner(WinningRules winningRules) {
        drawResultMap.merge(winningRules, 1, Integer::sum);
    }

    public int countOf(WinningRules winningRules) {
        return drawResultMap.get(winningRules);
    }

}
