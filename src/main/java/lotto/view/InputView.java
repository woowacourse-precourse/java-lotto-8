package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public final class InputView {
    private InputView() {}
    public static String readLine() {
        return Console.readLine();
    }

    public static void close() {
        Console.close();
    }
}
