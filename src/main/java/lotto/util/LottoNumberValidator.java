package lotto.util;

import lotto.exception.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.constant.Constants.*;

public class LottoNumberValidator {

    public static void validateReadLine(String readLine){
        checkBlank(readLine);
        checkSeparator(readLine);
        checkDigit(readLine);
    }

    public static void validateLottoNumber(List<Integer> numbers){
        checkLength(numbers);
        checkDuplicate(numbers);
        checkNumberInRange(numbers);
    }

    private static void checkBlank(String readLine){
        if(readLine == null || readLine.isBlank()){
            throw new InputBlankException();
        }
    }

    private static void checkSeparator(String readLine){
        if(readLine.charAt(0) == SEPARATOR) {
            throw new InvalidSeparatorException();
        }
        if(readLine.charAt(readLine.length()-1) == SEPARATOR){
            throw new InvalidSeparatorException();
        }
        if(readLine.contains(DUPLICATE_SEPARATOR)){
            throw new InvalidSeparatorException();
        }
    }

    private static void checkDigit(String readLine){
        String[] winningNumbers = readLine.split(String.valueOf(SEPARATOR));
        for(String numbers:winningNumbers){
            isTokenDigit(numbers);
        }
    }
    private static void isTokenDigit(String token){
        for(int i = 0; i < token.length(); i++){
            if(!Character.isDigit(token.charAt(i))){
                throw new IncludeCharException();
            }
        }
    }

    private static void checkLength(List<Integer> numbers){
        if(numbers.size() != LOTTO_NUMBER_SIZE){
            throw new NumbersSizeException();
        }
    }

    private static void checkDuplicate(List<Integer> numbers){
        Set<Integer> checkDuplicate = new HashSet<>(numbers);
        if(checkDuplicate.size() != numbers.size()){
            throw new NumberDuplicateException();
        }
    }

    private static void checkNumberInRange(List<Integer> numbers){
        boolean isValid = numbers.stream().anyMatch(
                number -> (number < LOTTO_NUMBER_RANGE_START || LOTTO_NUMBER_RANGE_END < number));
        if(isValid) {
            throw new NumberRangeException();
        }
    }
}
