package validation;

import constant.NumberConstant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NumberValidation {
    public boolean checkAnswerNumber(List<String> input) {
        if (input.size() != NumberConstant.LOTTO_NUMBER_LENGTH) {
            return false;
        }
        if (hasDuplicateNumber(input)) {
            return false;
        }
        return isInLottoRange(input);
    }

    private boolean hasDuplicateNumber(List<String> input) {
        Set<String> set = new HashSet<>();
        for (String s : input) {
            if (set.contains(s)) {
                return true;
            }
            set.add(s);
        }
        return false;
    }

    private boolean isInLottoRange(List<String> input) {
        for (String s : input) {
            int number;
            try {
                number = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                return false;
            }
            if (number < NumberConstant.LOTTO_NUMBER_MIN || number > NumberConstant.LOTTO_NUMBER_MAX) {
                return false;
            }
        }
        return true;
    }

    public boolean checkBonusNumber(String input, List<Integer> answerNumbers) {
        int bonusNumber;
        try {
            bonusNumber = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return false;
        }
        if (bonusNumber < NumberConstant.LOTTO_NUMBER_MIN || bonusNumber > NumberConstant.LOTTO_NUMBER_MAX) {
            return false;
        }
        return !containsValue(answerNumbers, bonusNumber);
    }

    private boolean containsValue(List<Integer> answerNumbers, int bonusNumber) {
        for (Integer number : answerNumbers) {
            if (number == bonusNumber) {
                return true;
            }
        }
        return false;
    }
}
