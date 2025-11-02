package lotto.View;

public class ConsoleOutput {
    private static final String ERROR_PREFIX = "[ERROR] ";

    public void printText(String outputText) {
        System.out.print(outputText);
    }

    public void printError(String errorMessage) {
        System.out.println(ERROR_PREFIX + errorMessage);
    }
}
