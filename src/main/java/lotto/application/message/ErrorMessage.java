package lotto.application.message;

public enum ErrorMessage implements BaseMessage{

    // Lotto 입력 관련 오류
    EMPTY_INPUT("[ERROR] 입력값이 비어 있습니다."),
    NON_NUMERIC_INPUT("[ERROR] 숫자만 입력 가능합니다."),
    OUT_OF_INT_RANGE("[ERROR] 입력값이 int 범위를 초과했습니다."),
    NON_POSITIVE_NUMBER("[ERROR] 0 이하의 숫자는 입력할 수 없습니다.");






    private final String message;

    ErrorMessage(String s) {
        message = s;
    }


    @Override
    public String getMessage() {
        return message;
    }
}
