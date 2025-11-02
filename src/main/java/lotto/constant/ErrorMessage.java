package lotto.constant;

public enum ErrorMessage {
    LOTTO_INVALID_SIZE("로또 번호는 6개여야 합니다."),
    LOTTO_DUPLICATED_NUMBER("로또 번호는 중복될 수 없습니다."),
    LOTTO_INVALID_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    PURCHASE_INVALID_AMOUNT("구입 금액은 1,000원 단위로 입력해야 합니다."),
    PURCHASE_MINIMUM_AMOUNT("최소 구입 금액은 1,000원입니다."),
    INPUT_EMPTY("입력값이 비어있습니다."),
    INPUT_INVALID_FORMAT("쉼표 사이에 빈 값이 있습니다."),
    INPUT_INVALID_NUMBER("숫자 형식이 아닙니다."),
    INPUT_WINNING_FORMAT("올바른 형식으로 입력해 주세요. 1부터 45까지의 숫자 중에 6개를 쉼표로 구분해야 합니다."),
    WINNING_INVALID_SIZE("당첨 번호는 6개여야 합니다."),
    WINNING_DUPLICATED_NUMBER("당첨 번호는 중복될 수 없습니다."),
    WINNING_INVALID_RANGE("당첨 번호는 1부터 45 사이의 숫자여야 합니다."),
    BONUS_INVALID_RANGE("보너스 번호는 1부터 45 사이여야 합니다."),
    BONUS_DUPLICATED_WITH_WINNING("보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }
    
    public String getMessage() {
        return PREFIX + message;
    }
}