package utils;

import constants.JudgeErrorMessage;
import constants.LottoSettingConstants;

import java.util.*;

public class Judge {
    private List<Integer> winningNumbers;
    private int bonusNumber;

    public Judge(List<Integer> winningNumbers, int bonusNumber) {
        checkWinningNumbersCount(winningNumbers);
        checkWinningNumbersInRange(winningNumbers);
        checkWinningNumbersDuplicate(winningNumbers);
        this.winningNumbers = new ArrayList<>(winningNumbers);

        checkBonusNumberInRange(bonusNumber);
        checkBonusNumberIsTaken(bonusNumber);
        this.bonusNumber= bonusNumber;
    }

    private void checkWinningNumbersInRange(List<Integer> winningNumbers) {
        int outOfRangeCount = (int) winningNumbers.stream()
                .filter(number -> number >= LottoSettingConstants.LOTTO_NUMBER_MIN)
                .filter(number -> number <= LottoSettingConstants.LOTTO_NUMBER_MAX)
                .count();

        if (outOfRangeCount != LottoSettingConstants.LOTTO_NUMBER_COUNT){
            throw new IllegalArgumentException(JudgeErrorMessage.WINNING_NUMBERS_OUT_OF_RANGE);
        }
    }
    private void checkWinningNumbersCount(List<Integer> winningNumbers) {
        if (winningNumbers.size() != LottoSettingConstants.LOTTO_NUMBER_COUNT){
            throw new IllegalArgumentException(JudgeErrorMessage.NOT_WINNING_NUMBER_COUNT);
        }
    }
    private void checkWinningNumbersDuplicate(List<Integer> winningNumbers){
        Set<Integer> winningNumberReduced = new HashSet<>(winningNumbers);
        if (winningNumbers.size() != winningNumberReduced.size()){
            throw new IllegalArgumentException(JudgeErrorMessage.DUPLICATE_WINNING_NUMBERS);
        }
    }

    private void checkBonusNumberInRange(int inputBonusNumber) {
        if (inputBonusNumber < LottoSettingConstants.LOTTO_NUMBER_MIN || inputBonusNumber > LottoSettingConstants.LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException(JudgeErrorMessage.WINNING_NUMBERS_OUT_OF_RANGE);
        }
    }

    private void checkBonusNumberIsTaken(int inputBonusNumber) {
       if (this.winningNumbers.contains(inputBonusNumber)) {
           throw new IllegalArgumentException(JudgeErrorMessage.BONUS_NUMBER_IN_WINNING_NUMBER);
       }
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
