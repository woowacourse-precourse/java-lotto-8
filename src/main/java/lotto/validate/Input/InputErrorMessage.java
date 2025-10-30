package lotto.validate.Input;

import static lotto.LogTag.ERROR;

public enum InputErrorMessage {

    BLANK_INPUT("입력이 비어있을수 없습니다.\n"),
    INVALID_MATCH_NUMBER_FORMAT("숫자와 구분기호(,)를 제외 한 문자는 입력할수 없습니다.\n"),
    INVALID_NUMBER_INPUT_FORMAT("숫자만 입력할수 있습니다.\n");

    private final String message;

    InputErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR.getTag() + message;
    }
}
