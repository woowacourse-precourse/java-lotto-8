package lotto.enums;

public enum ErrorMessage {
    // 입력 관련 에러
    INPUT_NULL("[ERROR] 입력값은 NULL일 수 없습니다."),
    INPUT_EMPTY("[ERROR] 입력값은 빈 문자열일 수 없습니다."),
    INPUT_BLANK("[ERROR] 입력값은 공백만으로 구성될 수 없습니다."),
    INPUT_ONLY_NUMBERS("[ERROR] 입력값에 문자열을 포함될 수 없습니다."),
    
    // 구분자 관련 에러
    CONSECUTIVE_COMMAS("[ERROR] 연속된 쉼표는 사용할 수 없습니다."),
    STARTS_WITH_COMMA("[ERROR] 입력값이 쉼표로 시작할 수 없습니다."),
    ENDS_WITH_COMMA("[ERROR] 입력값이 쉼표로 끝날 수 없습니다."),
    INVALID_DELIMITER("[ERROR] 쉼표(,)만 구분자로 사용할 수 있습니다."),

    // LOTTO 관련 에러
    LOTTO_IS_NULL("[ERROR] 로또 번호 리스트는 NULL일 수 없습니다."),
    LOTTO_IS_EMPTY("[ERROR] 로또 번호 리스트는 리스트는 비어있을 수 없습니다."),
    LOTTO_CONTAINS_NULL("[ERROR] 로또 번호 리스트에 NULL이 포함될 수 없습니다."),
    LOTTO_HAS_DUPLICATES("[ERROR] 로또 번호에 중복된 숫자가 있습니다."),
    INVALID_LOTTO_COUNT("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("[ERROR] 로또 번호의 범위는 1이상 45 이하입니다."),

    //당첨 번호 관련 에러,
    WINNING_NUMBERS_IS_NULL("[ERROR] 당첨 번호 리스트는 NULL일 수 없습니다."),
    WINNING_NUMBERS_IS_EMPTY("[ERROR] 당첨 번호 리스트는 리스트는 비어있을 수 없습니다."),
    WINNING_NUMBERS_CONTAINS_NULL("[ERROR] 당첨 번호 리스트에 NULL이 포함될 수 없습니다."),
    WINNING_NUMBERS_HAS_DUPLICATES("[ERROR] 당첨 번호에 중복된 숫자가 있습니다."),
    WINNING_NUMBER_OUT_OF_RANGE("[ERROR] 당첨 번호는 1이상 45 이하입니다."),
    INVALID_WINNING_NUMBERS_COUNT("[ERROR] 당첨 번호는 6개여야 합니다."),

    WALLET_IS_NULL("[ERROR] 구매 금액은 NULL일 수 없습니다."),
    WALLET_NOT_POSITIVE("[ERROR] 구매 금액은 양수여야 합니다."),
    WALLET_NOT_DIVISIBLE_BY_THOUSAND("[ERROR] 구매 금액은 1,000원 단위여야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
