package utils;

import java.util.*;

public class Judge {
    private List<Integer> winningNumbers;
    private int bonusNumber;

    public Judge(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = new ArrayList<>(winningNumbers);
        this.bonusNumber= bonusNumber;
    }

    public List<Integer> winningNumberCountsOfBatch(List<List<Integer>> batchMatrix) {
        List<Integer> winningNumberPerLotto = new ArrayList<>();

        for (List<Integer> lottoNumbers: batchMatrix) {
            int count = winningNumberCountsOfLotto(lottoNumbers);
            winningNumberPerLotto.add(count);
        }

        return winningNumberPerLotto;
    }

    private int winningNumberCountsOfLotto(List<Integer> singleLotto) {
        Set<Integer> lottoNumbers = new HashSet<>(singleLotto);
        lottoNumbers.retainAll(this.winningNumbers);

        return lottoNumbers.size();
    }

    public List<Integer> bonusNumberCountsOfBatch(List<List<Integer>> batchMatrix) {
        List<Integer> bonusNumberIncludedPerLotto= new ArrayList<>();

        for (List<Integer> lottoNumbers: batchMatrix) {
            if (lottoNumbers.contains(this.bonusNumber)) {
                bonusNumberIncludedPerLotto.add(1);
            } else {
                bonusNumberIncludedPerLotto.add(0);
            }
        }

        return bonusNumberIncludedPerLotto;
    }
}
