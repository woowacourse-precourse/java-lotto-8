package lotto.lotto.validate;

import lotto.config.constant.LottoConstant;
import lotto.lotto.exception.DuplicateLottoNumberException;
import lotto.lotto.exception.InvalidLottoRangeException;
import lotto.lotto.exception.InvalidLottoNumberSizeException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottoValidate {
    public static void validateNumberSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new InvalidLottoNumberSizeException();
        }
    }

    public static void validateRangeNumber(List<Integer> numbers){
        for(int number:numbers){
            if(number< LottoConstant.LOTTO_START_NUMBER || number>LottoConstant.LOTTO_END_NUMBER){
                throw new InvalidLottoRangeException();
            }
        }
    }

    public static void validateDuplicateNumber(List<Integer> numbers){
        Set<Integer> set = new HashSet<>();
        for(int number:numbers){
            if(set.contains(number)) throw new DuplicateLottoNumberException();
            set.add(number);
        }
    }
}
