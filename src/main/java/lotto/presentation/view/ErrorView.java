package lotto.presentation.view;

import lotto.presentation.ErrorMessages;

public class ErrorView {

    public static void renderError(ErrorMessages message, Object... args) {
        System.out.println("[ERROR] " + message.toMessage(args));
    }

}
