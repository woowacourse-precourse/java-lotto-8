package lotto.view.validate;

import lotto.config.constant.LottoConstant;
import lotto.view.exception.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidate {
    public static void validateIsNumber(String number) {
        for (int i = 0; i < number.length(); ++i) {
            if (number.charAt(i) < 48 || number.charAt(i) > 57) {
                throw new NotNumberInputException();
            }
        }
    }

    public static void validateInsufficientPurchaseAmountNumber(int number) {
        if (number < 1000) {
            throw new InsufficientPurchaseAmountException();
        }
    }

    public static void validateIsCorrectRange(String number){
        String result[] = number.split(",");
        for(String str:result){
            try {
                int val = Integer.parseInt(str);
                if (val < LottoConstant.LOTTO_START_NUMBER || val > LottoConstant.LOTTO_END_NUMBER) {
                    throw new InvalidLottoInputRangeException();
                }
            } catch (NumberFormatException e) {
                throw new NotNumberInputException();
            }
        }
    }

    public static void validateIsCorrectSizeInput(String number){
        String result[] = number.split(",");
        if(result.length!=LottoConstant.LOTTO_TOTAL_NUMBERS){
            throw new InvalidLottotInputNumberSizeException();
        }
    }

    public static void validateDuplicateNumber(String number){
        Set<Integer> set = new HashSet<>();
        String result[] = number.split(",");
        for(String str:result){
            if(set.contains(Integer.parseInt(str))){
                throw new DuplicateLottoInputNumberException();
            }
            set.add(Integer.parseInt(str));
        }
    }

    public static void validateDuplicateNumber(List<Integer> lottoNumbers, String number){
        for(int num:lottoNumbers){
            if(num==Integer.parseInt(number)){
                throw new DuplicateLottoInputNumberException();
            }
        }
    }
}
