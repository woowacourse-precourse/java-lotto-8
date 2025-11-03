package lotto;

public enum ErrorMessage {
    AMOUNT_NOT_NUMERIC("구입 금액은 양의 정수형태여야 합니다."),
    AMOUNT_INVALID_UNIT("구입 금액은 " + LottoConstants.LOTTO_PRICE + "원 단위여야 합니다."),
    AMOUNT_NOT_POSITIVE("금액은 0원 보다 작을 수 없습니다."),

    INVALID_NUMBER_COUNT("로또 번호는 " + LottoConstants.LOTTO_NUMBER_COUNT + "개여야 합니다."),
    NUMBER_OUT_OF_RANGE("번호는 " + LottoConstants.MIN_LOTTO_NUMBER + " ~ " + LottoConstants.MAX_LOTTO_NUMBER + " 범위의 숫자만 가능합니다."),
    DUPLICATE_NUMBERS("중복된 번호가 포함된 로또는 등록할 수 없습니다."),

    NUMBERS_NOT_NUMERIC("숫자가 아닌 값은 입력할 수 없습니다."),
    BONUS_DUPLICATE("보너스 번호는 당첨 번호와 중복될 수 없습니다."),;

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
