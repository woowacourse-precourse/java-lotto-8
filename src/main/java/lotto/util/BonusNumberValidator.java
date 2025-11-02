package lotto.util;

import lotto.domain.Lotto;
import lotto.exception.IncludeCharException;
import lotto.exception.InputBlankException;
import lotto.exception.NumberDuplicateException;
import lotto.exception.NumberRangeException;

import static lotto.constant.Constants.*;

public class BonusNumberValidator {
    public static void validateBonusReadLine(String readLine){
        checkBlank(readLine);
        checkDigit(readLine);
    }

    public static void validateBonusNumber(int bonus, Lotto winningLottos) {
        validateBonusDuplicateLotto(bonus, winningLottos);
        validateBonusRange(bonus);
    }


    private static void checkBlank(String readLine) {
        if(readLine == null || readLine.isBlank()){
            throw new InputBlankException();
        }
    }

    private static void checkDigit(String readLine) {
        for(int i = 0; i < readLine.length(); i++){
            if(!Character.isDigit(readLine.charAt(i))){
                throw new IncludeCharException();
            }
        }
    }

    private static void validateBonusRange(int bonus) {
        if ((bonus < LOTTO_NUMBER_RANGE_START) || (bonus > LOTTO_NUMBER_RANGE_END)) {
            throw new NumberRangeException();
        }
    }

    private static void validateBonusDuplicateLotto(int bonus, Lotto winningLottos) {
        if(winningLottos.isContainNumber(bonus)){
            throw new NumberDuplicateException();
        }
    }

}
