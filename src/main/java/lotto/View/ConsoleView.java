package lotto.View;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleView {
    public final ConsoleInput input;
    public final ConsoleOutput output;

    public ConsoleView(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
    }

    public String printAndGetInput(String message) {
        output.printText(message + System.lineSeparator());
        return input.readText();
    }

    public void printText(String outputText) {
        output.printText(outputText);
    }

    public void printError(String errorMessage) {
        output.printError(errorMessage);
    }

    public void closeConsole() {
        Console.close();
    }
}
