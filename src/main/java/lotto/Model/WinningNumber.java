package lotto.Model;

import java.util.*;
import java.util.stream.Collectors;

public class WinningNumber {

    private List<Integer> winningNumbers;

    public WinningNumber(String winningNumbers){

        validateIsEmpty(winningNumbers);
        validateInputFormat(winningNumbers);
        validateIsStartOrEndWithComma(winningNumbers);

        String[] numbers = winningNumbers.split(",");
        this.winningNumbers = Arrays.stream(numbers)
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toList());
        // Collections.sort(this.winningNumbers);

        validateWinningNumberCount(this.winningNumbers);
        validateNumberRange(this.winningNumbers);
        validateDuplicatedNumbers(this.winningNumbers);

    }

    public List<Integer> getWinningNumbers(){
        return this.winningNumbers;
    }

    private void validateIsEmpty(String input){
        if (input.isBlank()){
            throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력해야 합니다.");
        }
    }

    private void validateWinningNumberCount(List<Integer> numbers){
        if (numbers.size() != 6){
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private void validateInputFormat(String input){
        if (!input.matches("^[0-9,]+$")){
            throw new IllegalArgumentException("[ERROR] 당첨 번호에는 숫자와 쉼표 외에 다른 문자를 입력할 수 없습니다.");
        }
    }

    private void validateNumberRange(List<Integer> numbers){
        for (int number : numbers){
            if (number < 1 || number > 45){
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45까지의 숫자여야 합니다.");
            }
        }
    }

    private void validateDuplicatedNumbers(List<Integer> numbers){
        Set<Integer> noDupNumbers = new HashSet<>(numbers);

        if (numbers.size() != noDupNumbers.size()){
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복된 숫자를 입력할 수 없습니다.");
        }
    }

    private void validateIsStartOrEndWithComma(String input){
        if (input.startsWith(",") || input.endsWith(",")){
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자로 시작하고, 숫자로 끝나게 입력해야 합니다.");
        }
    }

}
