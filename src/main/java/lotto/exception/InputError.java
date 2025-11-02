package lotto.exception;

public enum InputError {
    PURCHASE_NULL("[ERROR] 구입금액이 null입니다."),
    PURCHASE_BLANK("[ERROR] 구입금액이 공백입니다."),
    PURCHASE_NON_DIGIT("[ERROR] 구입금액은 숫자만 입력해야 합니다."),
    PURCHASE_MINIMUM("[ERROR] 구입금액은 1,000원 이상이어야 합니다."),
    PURCHASE_UNIT("[ERROR] 구입금액은 1,000원 단위여야 합니다."),

    LOTTO_NULL("[ERROR] 로또 번호가 null입니다."),
    LOTTO_BLANK("[ERROR] 로또 번호가 공백입니다."),
    LOTTO_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_NON_DIGIT("[ERROR] 로또 번호는 숫자만 입력해야 합니다."),
    LOTTO_RANGE("[ERROR] 로또 번호는 1부터 45 사이여야 합니다."),
    LOTTO_DUPLICATE("[ERROR] 로또 번호는 중복되지 않아야 합니다."),

    BONUS_NULL("[ERROR] 보너스 번호가 null입니다."),
    BONUS_BLANK("[ERROR] 보너스 번호가 공백입니다."),
    BONUS_NON_DIGIT("[ERROR] 보너스 번호는 숫자만 입력해야 합니다."),
    BONUS_RANGE("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다."),

    LOTTO_AND_BONUS_DUPLICATED("[ERROR] 로또 번호와 보너스 번호는 중복되지 않아야 합니다."),
    TICKETS_NULL("[ERROR] 티켓이 null입니다.");

    private final String message;

    InputError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
