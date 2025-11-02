package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.ErrorMessage;

public class InputView {

    private String readLine(String message) {
        System.out.println(message);
        String input = Console.readLine();
        validateNotEmpty(input);
        return input;
    }

    private void validateNotEmpty(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT);
        }
    }

    public String readAmount() {
        return readLine("구입금액을 입력해 주세요.");
    }

    public String readWinningNumbers() {
        return readLine("당첨 번호를 입력해 주세요.");
    }

    public String readBonusNumber() {
        return readLine("보너스 번호를 입력해 주세요.");
    }
}
