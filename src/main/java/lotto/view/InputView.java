package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class InputView {
    private final String moneyInputMessage = "구입금액을 입력해 주세요.";

    public int getMoney() {
        System.out.println(moneyInputMessage);
        String input = Console.readLine();

        boolean isNumericString = Pattern.matches("^[1-9]\\d*$", input);

        if (!isNumericString) {
            throw new IllegalArgumentException();
        }
        return Integer.parseInt(input);
    }
}
