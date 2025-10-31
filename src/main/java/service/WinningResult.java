package service;

import java.util.HashMap;
import java.util.Map;

public class WinningResult {


    //key : 등수 , value : 개수  //당첨 내역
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
            System.out.println(s + " : " + winningResult.get(s));
        }
    }
}
