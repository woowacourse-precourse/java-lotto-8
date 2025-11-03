package lotto.Input;

import java.util.Arrays;
import java.util.List;

public class WinningNumbersStrategy implements InputStrategy<List<Integer>>{
    @Override
    public List<Integer> parseInput(String input) {
        return Arrays.stream(input.split(","))
                .map(this::parserInt)
                .toList();
    }

    private int parserInt(String input){
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 잘못된 당첨번호 형식입니다.");
        }
    }

    @Override
    public void validate(List<Integer> winningNumbers) {
        if(winningNumbers.size() != 6){
            throw new IllegalArgumentException("[ERROR] 당첨 번호의 개수는 6개여야 합니다..");
        }
        for (Integer number : winningNumbers) {
            if(number < 1 || number > 45){
                throw new IllegalArgumentException("[ERROR] 당첨 번호의 범위는 1~45입니다.");
            }
        }
    }
}
