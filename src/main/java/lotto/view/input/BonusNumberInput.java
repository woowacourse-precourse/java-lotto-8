package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class BonusNumberInput implements Input {

    private static final String numberPattern = "^\\d+$";


    @Override
    public Integer readInput() {
        String input = Console.readLine();
        validatePattern(input);
        validateInput(Integer.parseInt(input));
        return Integer.parseInt(input);
    }

    public void validateInput(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("1부터 45까지의 숫자만 가능합니다.");
        }
    }

    public void validatePattern(String bonusNumber) {
        if (!Pattern.matches(numberPattern, bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호를 다시 입력해 주세요.");
        }
    }
}
