package lotto.exception;

public enum ErrorMessage {

    // 로또 번호 관련
    LOTTO_SIZE_INVALID("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("[ERROR] 로또 번호는 1부터 45 사이여야 합니다."),
    LOTTO_NUMBER_DUPLICATED("[ERROR] 로또 번호는 중복될 수 없습니다."),

    // 구입 금액 관련
    INVALID_PURCHASE_AMOUNT("[ERROR] 구입 금액은 0원 이하일 수 없습니다."),
    INVALID_PURCHASE_COUNT("[ERROR] 로또 수량은 1개 이상이어야 합니다."),
    PURCHASE_AMOUNT_NOT_DIVISIBLE_BY_THOUSAND("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),

    // 당첨 번호 및 보너스 관련
    WINNING_NUMBER_INVALID("[ERROR] 모든 번호는 1부터 45 사이여야 합니다."),
    BONUS_NUMBER_DUPLICATED("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    // 입력 형식 관련
    INVALID_INPUT_FORMAT("[ERROR] 번호는 쉼표(,)로만 구분해야 합니다."),
    INVALID_NUMBER_FORMAT("[ERROR] 숫자만 입력해야 합니다."),
    EMPTY_INPUT("[ERROR] 입력은 비어 있을 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
