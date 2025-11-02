package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;

public class BonusNumberInput implements Input {


    @Override
    public Integer readInput() {
        int bonusNumber = Integer.parseInt(Console.readLine());
        validateInput(bonusNumber);
        return bonusNumber;
    }

    public void validateInput(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("1부터 45까지의 숫자만 가능합니다.");
        }
    }
}
