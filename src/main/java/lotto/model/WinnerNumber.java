package lotto.model;

import java.util.List;

public class WinnerNumber extends Lotto{
    Integer bonusNumber;

    public WinnerNumber(List<Integer> numbers, Integer bonusNumber) {
        super(numbers);
        super.bonusNumberValidation(bonusNumber);
        this.bonusNumber = bonusNumber;
    }
}
