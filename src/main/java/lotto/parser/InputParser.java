package lotto.parser;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.exception.LottoException;

public class InputParser {

    public static List<Integer> parseNumbers(String numList){
        String [] strNumList = numList.split(",");
        validateInputFormat(strNumList);
        List<Integer> lottoNumbers = Arrays.stream(strNumList).map(Integer::parseInt).toList();
        validateWinningNumbers(lottoNumbers);
        return lottoNumbers;
    }

    private static void validateWinningNumbers(List<Integer> winningNumbers){
        validateSize(winningNumbers);
        validateRange(winningNumbers);
        validateDuplicate(winningNumbers);
    }

    private static void validateInputFormat(String [] strNumList){
        for(String str : strNumList){
            if(str.startsWith("0")){
                throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_INPUT_FORMAT);
            }
        }
    }

    private static void validateSize(List<Integer> winningNumbers) {
        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_SIZE);
        }
    }

    private static void validateDuplicate(List<Integer> winningNumbers){
        Set<Integer> numSets = new HashSet<>(winningNumbers);
        if(numSets.size() != 6){
            throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_DUPLICATE);
        }
    }

    private static void validateRange(List<Integer> winningNumbers){
        for(Integer number : winningNumbers){
            if(number <= 0 || number > 45){
                throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_RANGE);
            }
        }
    }


}
