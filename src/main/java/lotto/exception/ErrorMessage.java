package lotto.exception;

public enum ErrorMessage {
    EMPTY_ERROR("빈 문자를 입력하셨습니다."),
    NOT_MULTIPLE_OF_PRICE_PER_LOTTO("구매 금액은 1,000의 배수여야 합니다"),
    INPUT_ERROR("허용되지 않는 문자가 있습니다. 입력은 정수와 `,` 만 가능합니다"),
    NOT_POSITIVE_NUMBER("양의 정수만 입력해주세요."),
    MAXIMUM_MAXIMUM_BUYING_AMOUNT_ERROR("`복권 및 복권기금법`에 따라 최대 100,000원 까지만 구매 가능합니다"),
    NUMBER_UNIQUENESS_ERROR("각 숫자는 달라야됩니다. 중복을 허락하지 않습니다"),
    LOTTO_NUMBER_RANGE_ERROR("당첨 번호는 1 ~ 45 사이의 숫자이여야 합니다"),
    LOTTO_SIZE_ERROR("6개의 숫자를 입력해주세요"),
    BONUS_NUMBER_UNIQUENESS_ERROR("보너스 번호는 당첨 번호와 달라야 합니다");

    private final String message;
    private static final String ERROR_PREFIX = "[ERROR] ";

    ErrorMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return ERROR_PREFIX + message;
    }
}
