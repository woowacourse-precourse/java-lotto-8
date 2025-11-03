package lotto.Input;

import java.util.ArrayList;
import java.util.List;

public class BonusNumberStrategy implements InputStrategy<Integer>{

    private final List<Integer> winningNumbers;

    public BonusNumberStrategy(List<Integer> winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    @Override
    public Integer parseInput(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자 형태여야합니다.");
        }
    }

    @Override
    public void validate(Integer bonusNumber) {
        if(winningNumbers.contains(bonusNumber)){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨번호와 중복될수 없습니다.");
        }
        if (bonusNumber < 1 || bonusNumber>45){
            throw new IllegalArgumentException("[ERROR] 보너스 번호 범위는 1~45 사이여야합니다.");
        }
    }
}
