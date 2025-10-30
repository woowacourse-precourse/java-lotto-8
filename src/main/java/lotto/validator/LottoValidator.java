package lotto.validator;

import lotto.Error.Error;
import lotto.constant.Constant;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottoValidator {

    public boolean checkAmountUnits(int amount) {
        if(amount % Constant.MIN_AMOUNT > 0) {
            throw new IllegalArgumentException(Error.INVALID_AMOUNT_UNIT.getMessage());
        }
        return true;
    }

    public boolean checkSizeOfAmount(int amount) {
        if(amount < Constant.MIN_AMOUNT || amount > Constant.MAX_AMOUNT) {
            throw new IllegalArgumentException(Error.OUT_OF_AMOUNT_LIMIT.getMessage());
        }
        return true;
    }

    public boolean checkDuplication(List<Integer> numbers) {
        Set<Integer> checker = new HashSet<>(numbers);
        if(checker.size() != numbers.size()) {
            throw new IllegalArgumentException(Error.DUPLICATE_BALL_NUMBER.getMessage());
        }
        return true;
    }

    public boolean checkDuplication(List<Integer> numbers, int bonus){
        numbers.forEach(number -> {
            if(number == bonus){
                throw new IllegalArgumentException(Error.DUPLICATE_BALL_NUMBER.getMessage());
            }
        });
        return true;
    }

    public boolean checkBallNumber(List<Integer> numbers) {
        numbers.forEach(number -> {
            if(number < Constant.MIN_BALL_NUMBER || number > Constant.MAX_BALL_NUMBER) {
                throw new IllegalArgumentException(Error.INVALID_BALL_NUMBER.getMessage());
            }
        });
        return true;
    }

    public void checkBallCount(List<Integer> numbers) {
        if (numbers.size() != Constant.BALL_COUNT) {
            throw new IllegalArgumentException(Error.INVALID_BALL_COUNT.getMessage());
        }
    }
}
