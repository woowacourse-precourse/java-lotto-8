package lotto.adapter.console;

import lotto.port.output.OutputPort;

public class ConsoleOutputAdapter implements OutputPort {
    @Override
    public void printLine(String message) {
        System.out.println(message);
    }

    @Override
    public void printError(String message) {
        System.out.println("[ERROR] " + message);
    }
}
