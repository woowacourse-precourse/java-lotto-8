package lotto.common;

public enum ErrorMessage {
    INVALID_LOTTO_SIZE("로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_LOTTO_NUMBER("로또 번호는 중복될 수 없습니다."),
    EMPTY_LOTTOS("1장 이상의 로또가 필요합니다."),
    INVALID_PURCHASE_AMOUNT_POSITIVE("로또 구입 금액은 1원 이상이어야 합니다."),
    INVALID_PURCHASE_AMOUNT_UNIT("로또 구입 금액은 1,000원 단위여야 합니다."),
    DUPLICATED_BONUS_NUMBER("당첨 번호와 보너스 번호는 중복될 수 없습니다."),
    INVALID_AMOUNT_NUMBER("구입 금액은 숫자여야 합니다."),
    INVALID_BONUS_NUMBER("보너스 번호는 숫자여야 합니다."),
    INVALID_WINNING_NUMBER("당첨 번호는 숫자여야 합니다.");

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }
}
