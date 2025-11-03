package lotto.Error;

public enum Errorcode {
    NOT_SEPERATED_BY_THOUSAND("[ERROR] 1000으로 나누어 떨어지는 금액이 아닙니다."),
    INVALID_PRICE("[ERROR] 유효하지 않은 입력 금액입니다."),
    INVALID_BONUS_NUM("[ERROR] 보너스 번호는 양의 정수여야 합니다."),
    INVALID_LOTTO_NUMBER_RANGE("[ERROR] 로또 번호는 1과 45 사이여야 합니다."),
    INVALID_NUMBER_LIST("[ERROR] 로또 번호는 쉼표(,)로 구분되어야 합니다."),
    INVALID_NUMBER_LIST_LENGTH("[ERROR] 당첨 번호는 6개여야 합니다."),
    DUPLICATED_NUMBER_LIST("[ERROR] 로또 번호에 중복된 숫자가 있으면 안됩니다."),
    DUPLICATED_BONUS_NUMBER("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    Errorcode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
