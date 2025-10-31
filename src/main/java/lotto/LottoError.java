package lotto;

public enum LottoError {
    INVALID_COUNT("[ERROR] 로또 번호는 %d개여야 합니다."),
    DUPLICATED_NUMBER("[ERROR] 로또 번호에 중복된 숫자가 존재합니다."),
    OUT_OF_RANGE("[ERROR] 로또 번호는 %d부터 %d 사이의 숫자여야 합니다."),
    INDIVISIBLE_AMOUNT("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_NUMBER("[ERROR] 숫자를 입력해 주세요."),
    INVALID_AMOUNT("[ERROR] 구입 금액은 0 초과이어야 합니다.")
    ;


    private final String message;

    LottoError(String message) {
        this.message = message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }

    public String getMessage() {
        return message;
    }
}