package utils;

import java.util.ArrayList;
import java.util.List;

public class Judge {
    private List<Integer> winningNumbers;
    private int bonusNumber;

    public Judge(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = new ArrayList<>(winningNumbers);
        this.bonusNumber= bonusNumber;
    }

    public List<Integer> winningNumberCountsOfBatch(List<List<Integer>> batchMatrix) {
        return new ArrayList<>();
    }

    public List<Integer> bonusNumberCountsOfBatch(List<List<Integer>> batchMatrix) {
        return new ArrayList<>();
    }
}
