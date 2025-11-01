package lotto.util;

import java.util.Objects;

public enum ErrorMessages {

    IS_EMPTY_OR_NULL("입력값이 비어있거나 공백입니다."),
    IS_NOT_DIGITS("숫자가 아닌 다른 값이 입력되었습니다."),
    IS_NOT_IN_BOUNDARY("구입 금액은 %s원 이상, %s원 이하여야 합니다."),
    IS_NOT_DIVIDED_BY_THOUSAND("구입 금액은 %s원 단위여야 합니다."),
    IS_END_WITH_DELIMITER("당첨 번호 형식이 올바르지 않습니다.");

    private static final String ERROR_MESSAGE_HEADER = "[ERROR] ";
    private final String messageTemplate;

    ErrorMessages(String messageTemplate) {
        this.messageTemplate = messageTemplate;
    }

    public String getErrorMessage() {
        return String.format("%s%s", ERROR_MESSAGE_HEADER, messageTemplate);
    }

    public String getFormattedErrorMessage(Objects... args) {
        String formattedMessage = String.format(messageTemplate, args);
        return String.format("%s%s", ERROR_MESSAGE_HEADER, formattedMessage);
    }
}
