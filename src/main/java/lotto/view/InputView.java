package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private InputView() {
    }

    public static String readLine(String prompt) {
        System.out.println(prompt);
        return Console.readLine();
    }
}
