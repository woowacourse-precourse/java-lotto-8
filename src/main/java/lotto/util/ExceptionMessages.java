package lotto.util;

public enum ExceptionMessages {

    NULL_INPUT("[ERROR] null이 입력되었습니다."),
    BLANK_INPUT("[ERROR] 빈 문자열이 입력되었습니다."),
    NON_NUMERIC_INPUT("[ERROR] 숫자 형식이 아닌 문자열이 입력되었습니다."),
    WRONG_PURCHASE_UNIT_INPUT(String.format("[ERROR] %d원 단위로 입력해주세요.", Configs.PURCHASE_AMOUNT_UNIT.get())),
    LESS_THAN_MINIMUM(String.format("[ERROR] %d 이상의 값을 입력해주세요.", Configs.MINIMUM_PURCHASE_AMOUNT.get())),
    MORE_THAN_MAXIMUM(String.format("[ERROR] %d 이하의 값을 입력해주세요.", Configs.MAXIMUM_PURCHASE_AMOUNT.get())),
    LESS_THAN_MINIMUM_LOTTO_NUMBER(String.format("[ERROR] %d 이상의 값을 입력해주세요.", Configs.MIN_LOTTO_NUMBER.get())),
    MORE_THAN_MAXIMUM_LOTTO_NUMBER(String.format("[ERROR] %d 이하의 값을 입력해주세요.", Configs.MAX_LOTTO_NUMBER.get())),
    WRONG_LOTTO_NUMBERS_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    DUPLICATED_NUMBERS("[ERROR] 로또 당첨 번호에는 중복된 수가 존재할 수 없습니다."),
    BONUS_NUMBER_DUPLICATED("[ERROR] 보너스 번호는 로또 당첨 번호와 중복될 수 없습니다.")

    ;

    private final String message;

    ExceptionMessages(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
