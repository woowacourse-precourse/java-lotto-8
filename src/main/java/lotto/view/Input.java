package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    public String consoleInput() {
        return Console.readLine();
    }

    public void consoleClose() {
        Console.close();
    }
}
