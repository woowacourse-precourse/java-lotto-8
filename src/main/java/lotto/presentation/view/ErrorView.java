package lotto.presentation.view;

import lotto.presentation.ErrorMessages;

public class ErrorView {

    private static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";

    public static void renderError(ErrorMessages message, Object... args) {
        System.out.println(ERROR_MESSAGE_PREFIX + message.toMessage(args));
    }

}
