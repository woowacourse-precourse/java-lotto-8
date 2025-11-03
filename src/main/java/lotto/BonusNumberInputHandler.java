package lotto;

import camp.nextstep.edu.missionutils.Console;

public class BonusNumberInputHandler {
    private static final String INPUT_PROMPT = "보너스 번호를 입력해 주세요.";

    public int readBonusNumber() {
        System.out.println(INPUT_PROMPT);
        String input = Console.readLine();
        return parseAndValidate(input);
    }

    public int parseAndValidate(String input) {
        int bonusNumber = parseNumber(input);
        validateRange(bonusNumber);
        return bonusNumber;
    }

    private int parseNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }

    private void validateRange(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}

