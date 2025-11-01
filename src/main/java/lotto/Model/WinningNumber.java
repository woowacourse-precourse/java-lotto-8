package lotto.Model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumber {

    private List<Integer> winningNumbers;

    public WinningNumber(String winningNumbers){

        validateIsEmpty(winningNumbers);
        validateInputFormat(winningNumbers);

        String[] numbers = winningNumbers.split(",");
        this.winningNumbers = Arrays.stream(numbers)
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toList());
        // Collections.sort(this.winningNumbers);

        validateWinningNumberCount(this.winningNumbers);
        validateNumberRange(this.winningNumbers);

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
        if (!input.matches("^[1-9,]+$")){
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

}
