package lotto.exception;

public enum LottoErrorMessage {

    INVALID_UNIT_OF_MONEY("금액은 1000원 단위여야 합니다."),
    TOO_LITTLE_MONEY("금액은 1000원 이상이어야 합니다."),
    MONEY_IS_NUMBER_TYPE("금액은 숫자여야 합니다."),

    LOTTO_NUMBER_OUT_OF_RANGE("로또 번호 범위 외에 존재합니다."),
    DUPLICATED_LOTTO_NUMBER("로또 번호가 중복되었습니다."),
    LOTTO_NUMBER_IS_NUMBER_TYPE("로또 번호는 숫자여야 합니다."),
    INVALID_LOTTO_SIZE("유효하지 않은 로또 번호 개수입니다."),

    WINNING_NUMBER_OUT_OF_RANGE("당첨 번호가 범위 외에 존재합니다."),

    BONUS_NUMBER_OUT_OF_RANGE("보너스 번호 범위 외에 존재합니다."),
    DUPLICATED_BONUS_NUMBER("보너스 번호가 중복되었습니다."),
    BONUS_NUMBER_IS_NUMBER_TYPE("보너스 번호는 숫자여야 합니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + this.message;
    }
}
