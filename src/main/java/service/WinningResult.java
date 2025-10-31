package service;

import java.util.HashMap;
import java.util.Map;

public class WinningResult {

    private final Map<Integer, Integer> winningResult = new HashMap<>();


    public void init() {
        for (int i = 1; i <= 5; i++) {
            winningResult.put(i, 0);
        }
    }


}
