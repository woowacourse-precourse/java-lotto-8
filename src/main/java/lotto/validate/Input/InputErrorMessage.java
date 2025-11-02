package lotto.validate.Input;

import static lotto.validate.LogTag.ERROR;

public enum InputErrorMessage {

    BLANK_INPUT("입력이 비어있을수 없습니다.\n"),
    INVALID_MATCH_NUMBER_FORMAT("당첨 번호 입력 형식이 잘못 되었습니다 (입력 예시) -> 1,2,3,4,5,6 \n"),
    INVALID_NUMBER_INPUT_FORMAT("숫자만 입력할수 있습니다.\n");

    private final String message;

    InputErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR.getTag() + message;
    }
}
