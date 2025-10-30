package lotto.adapter.console;

import camp.nextstep.edu.missionutils.Console;
import lotto.port.input.InputPort;

public class ConsoleInputAdapter implements InputPort {
    @Override
    public String readLine() {
        return Console.readLine();
    }
}
