package lotto.exception;

public enum ErrorMassage {
    INPUT_BLACK_EXCEPTION_MESSAGE("[ERROR] 빈칸이 입력되었습니다."),
    DATA_TYPE_RANGE_EXCEPTION_MESSAGE("[ERROR] 입력값이 허용된 범위를 벗어났습니다"),
    MONEY_ZERO_EXCEPTION_MESSAGE("[ERROR] 금액은 0이 될 수 없습니다."),
    INCLUDE_CHAR_EXCEPTION_MESSAGE("[ERROR] 문자가 포함되어 있습니다"),
    MONEY_UNIT_DIVIDE_EXCEPTION_MESSAGE("[ERROR] 입력은 1000원단위이여야 합니다."),
    NUMBER_DUPLICATION_EXCEPTION_MESSAGE("[ERROR] 중복된 숫자가 존재합니다."),
    NUMBER_RANGE_EXCEPTION_MESSAGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    NUMBER_SIZE_EXCEPTION_MESSAGE("[ERROR] 로또 번호는 6자리 숫자여야 합니다."),
    NULL_POINTER_EXCEPTION_MASSAGE("[ERROR] 서버 오류가 발생하였습니다."),
    INVALID_SEPARATOR_EXCEPTION_MESSAGE("[ERROR] 쉼표를 잘못사용하였습니다.");


    private String message;

    ErrorMassage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
