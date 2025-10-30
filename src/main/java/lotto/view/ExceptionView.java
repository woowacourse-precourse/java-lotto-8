package lotto.view;

public class ExceptionView {
    private static final String ERROR_PREFIX = "[ERROR] ";

    public void printExceptionOutput(String error) {
        System.out.println(ERROR_PREFIX + error);
    }
}
