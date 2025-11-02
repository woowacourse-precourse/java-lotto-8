package lotto.util;

public enum ErrorMessages {

    IS_EMPTY_OR_NULL("입력값이 비어있거나 공백입니다."),
    IS_NOT_DIGITS("숫자가 아닌 다른 값이 입력되었습니다."),
    IS_NOT_IN_BOUNDARY("구입 금액은 %d원 이상, %d원 이하여야 합니다."),
    IS_NOT_DIVIDED_BY_THOUSAND("구입 금액은 %d원 단위여야 합니다."),
    IS_END_WITH_DELIMITER("당첨 번호 형식이 올바르지 않습니다."),
    LOTTO_INVALID_COUNT("로또 번호는 %d개여야 합니다."),
    LOTTO_HAS_DUPLICATES("로또 번호에 중복된 숫자가 있습니다."),
    LOTTO_OUT_OF_RANGE("로또 번호는 %d이상 %d이하여야 합니다."),
    BONUS_HAS_DUPLICATES("보너스 번호가 로또 번호와 중복되었습니다."),
    BONUS_OUT_OF_RANGE("보너스 번호는 %d이상 %d이하여야 합니다.");

    private static final String ERROR_MESSAGE_HEADER = "[ERROR] ";
    private final String messageTemplate;

    ErrorMessages(String messageTemplate) {
        this.messageTemplate = messageTemplate;
    }

    public String getErrorMessage() {
        return String.format("%s%s", ERROR_MESSAGE_HEADER, messageTemplate);
    }

    public String getFormattedErrorMessage(Object... args) {
        String formattedMessage = String.format(messageTemplate, args);
        return String.format("%s%s", ERROR_MESSAGE_HEADER, formattedMessage);
    }
}
