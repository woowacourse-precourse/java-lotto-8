package utils;

import constants.JudgeErrorMessage;
import constants.LottoSettingConstants;

import java.util.*;

public class Judge {
    private List<Integer> winningNumbers;
    private int bonusNumber;

    public Judge(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumber(winningNumbers);
        this.winningNumbers = new ArrayList<>(winningNumbers);

        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public static void validateWinningNumber(List<Integer> winningNumbers) {
        checkWinningNumbersCount(winningNumbers);
        checkWinningNumbersInRange(winningNumbers);
        checkWinningNumbersDuplicate(winningNumbers);
    }

    private void validateBonusNumber(int bonusNumber) {
        checkBonusNumberInRange(bonusNumber);
        checkBonusNumberIsTaken(bonusNumber);
    }

    private static void checkWinningNumbersInRange(List<Integer> winningNumbers) {
        int outOfRangeCount = (int) winningNumbers.stream()
                .filter(number -> number >= LottoSettingConstants.LOTTO_NUMBER_MIN)
                .filter(number -> number <= LottoSettingConstants.LOTTO_NUMBER_MAX)
                .count();

        if (outOfRangeCount != LottoSettingConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(JudgeErrorMessage.WINNING_NUMBERS_OUT_OF_RANGE);
        }
    }

    private static void checkWinningNumbersCount(List<Integer> winningNumbers) {
        if (winningNumbers.size() != LottoSettingConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(JudgeErrorMessage.NOT_WINNING_NUMBER_COUNT);
        }
    }

    private static void checkWinningNumbersDuplicate(List<Integer> winningNumbers) {
        Set<Integer> winningNumberReduced = new HashSet<>(winningNumbers);
        if (winningNumbers.size() != winningNumberReduced.size()) {
            throw new IllegalArgumentException(JudgeErrorMessage.DUPLICATE_WINNING_NUMBERS);
        }
    }

    private void checkBonusNumberInRange(int inputBonusNumber) {
        boolean isNumberInRange = inputBonusNumber < LottoSettingConstants.LOTTO_NUMBER_MIN ||
                inputBonusNumber > LottoSettingConstants.LOTTO_NUMBER_MAX;

        if (isNumberInRange) {
            throw new IllegalArgumentException(JudgeErrorMessage.BONUS_NUMBERS_OUT_OF_RANGE);
        }
    }

    private void checkBonusNumberIsTaken(int inputBonusNumber) {
        if (this.winningNumbers.contains(inputBonusNumber)) {
            throw new IllegalArgumentException(JudgeErrorMessage.BONUS_NUMBER_IN_WINNING_NUMBER);
        }
    }

    private int winningNumberCountsOfLotto(List<Integer> singleLotto) {
        Set<Integer> lottoNumbers = new HashSet<>(singleLotto);
        lottoNumbers.retainAll(this.winningNumbers);

        return lottoNumbers.size();
    }

    public List<Integer> winningNumberCountsOfBatch(List<List<Integer>> batchMatrix) {
        List<Integer> winningNumberPerLotto = new ArrayList<>();

        for (List<Integer> lottoNumbers : batchMatrix) {
            int count = winningNumberCountsOfLotto(lottoNumbers);
            winningNumberPerLotto.add(count);
        }

        return winningNumberPerLotto;
    }

    public List<Integer> bonusNumberCountsOfBatch(List<List<Integer>> batchMatrix) {
        List<Integer> bonusNumberIncludedPerLotto = new ArrayList<>();

        for (List<Integer> lottoNumbers : batchMatrix) {
            if (lottoNumbers.contains(this.bonusNumber)) {
                bonusNumberIncludedPerLotto.add(1);
            } else {
                bonusNumberIncludedPerLotto.add(0);
            }
        }

        return bonusNumberIncludedPerLotto;
    }
}
