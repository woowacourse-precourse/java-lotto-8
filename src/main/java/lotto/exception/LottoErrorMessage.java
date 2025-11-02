package lotto.exception;

public enum LottoErrorMessage {

    INVALID_UNIT_OF_MONEY("금액은 1000원 단위여야 합니다."),
    TOO_LITTLE_MONEY("금액은 1000원 이상이어야 합니다."),

    LOTTO_NUMBER_OUT_OF_RANGE("입력된 번호가 범위 외에 존재합니다."),
    DUPLICATED_LOTTO_NUMBER("로또 번호가 중복되었습니다."),
    INVALID_LOTTO_SIZE("유효하지 않은 로또 번호 개수입니다."),

    WINNING_NUMBER_OUT_OF_RANGE("당첨 번호가 범위 외에 존재합니다."),

    BONUS_NUMBER_OUT_OF_RANGE("보너스 번호 범위 외에 존재합니다."),
    NOT_NUMERIC_VALUE("입력된 값이 숫자가 아닙니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + this.message;
    }
}
