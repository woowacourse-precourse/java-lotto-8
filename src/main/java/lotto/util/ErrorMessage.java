package lotto.util;

public enum ErrorMessage {
    NOT_A_NUMBER("[ERROR] 숫자를 입력하세요."),
    INVALID_CSV_FORMAT("[ERROR] 올바른 쉼표 구분 형식으로 입력하세요."),

    AMOUNT_MIN_1000("[ERROR] 구입 금액은 1,000원 이상이어야 합니다."),
    AMOUNT_UNIT_1000("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),

    WIN_SIZE_6("[ERROR] 당첨 번호는 6개여야 합니다."),
    WIN_DUPLICATE("[ERROR] 당첨 번호에 중복이 있습니다."),
    LOTTO_DUPLICATE("[ERROR] 로또 번호에 중복이 있습니다."),
    NUMBER_OUT_OF_RANGE("[ERROR] 번호는 1부터 45 사이여야 합니다."),
    BONUS_DUPLICATE_WITH_WIN("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }


}
