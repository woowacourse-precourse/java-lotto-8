package lotto.exception;

public class ExceptionPrinter {
    private static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";

    public static void printError(LottoException e) {
        System.out.println(ERROR_MESSAGE_PREFIX + e.getMessage());
    }
}
