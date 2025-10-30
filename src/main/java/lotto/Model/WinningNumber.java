package lotto.Model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumber {

    private List<Integer> winningNumbers;
    private int bonusNumber;

    public WinningNumber(String winningNumbers, String bonusNumber){

        String[] numbers = winningNumbers.split(",");
        this.winningNumbers = Arrays.stream(numbers)
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toList());
        Collections.sort(this.winningNumbers);

        this.bonusNumber = Integer.parseInt(bonusNumber);

    }

    public List<Integer> getWinningNumbers(){
        return this.winningNumbers;
    }

    public int getBonusNumber(){
        return this.bonusNumber;
    }

}
