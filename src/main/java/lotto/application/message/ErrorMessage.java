package lotto.application.message;

public enum ErrorMessage implements BaseMessage{

    // Lotto 입력 관련 오류
    EMPTY_INPUT("[ERROR] 입력값이 비어 있습니다."),
    NON_NUMERIC_INPUT("[ERROR] 숫자만 입력 가능합니다."),
    OUT_OF_INT_RANGE("[ERROR] 입력값이 int 범위를 초과했습니다."),
    NON_POSITIVE_NUMBER("[ERROR] 0 이하의 숫자는 입력할 수 없습니다."),

    // Lotto 도메인 오류
    INVALID_PURCHASE_UNIT("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),

    // Lotto 번호 검증 관련 오류
    INVALID_WINNING_SIZE("[ERROR] 당첨 번호는 정확히 6개여야 합니다."),
    DUPLICATED_WINNING_NUMBER("[ERROR] 당첨 번호에 중복된 숫자가 있습니다."),
    INVALID_NUMBER_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_BONUS_RANGE("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_WITH_BONUS("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");






    private final String message;

    ErrorMessage(String s) {
        message = s;
    }


    @Override
    public String getMessage() {
        return message;
    }
}
