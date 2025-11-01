package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class BonusNumberInput implements Input {

    @Override
    public void readInput() {
        int bonusNumber = Integer.parseInt(Console.readLine());
        validateInput(bonusNumber);
    }

    public void validateInput(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("1부터 45까지의 숫자만 가능합니다.");
        }
    }
}
