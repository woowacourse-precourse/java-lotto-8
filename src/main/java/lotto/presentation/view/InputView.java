package lotto.presentation.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.InputParser;

public class InputView {

    private InputView() {
    }

    public static int readAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return InputParser.toInt(input);
    }
}
