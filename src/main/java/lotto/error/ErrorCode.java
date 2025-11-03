package lotto.error;

public enum ErrorCode {

    // 로또 관련 에러
    DUPLICATE_LOTTO_NUMBER("중복된 숫자가 있습니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("로또 범위에 맞지 않는 숫자 입니다."),
    INVALID_LOTTO_NUMBER_COUNT("로또 개수가 맞지 않습니다."),
    NOT_FOUND_LOTTO("로또가 존재하지 않습니다."),
    
    // 입력 형식 에러
    INVALID_INPUT_FORMAT("입력 형식에 맞지 않습니다."),
    
    // 금액 관련 에러
    NEGATIVE_MONEY("돈은 양수여야 합니다."),
    INVALID_MONEY_UNIT("화폐 단위에 맞지 않습니다."),
    VALIDATION_PURCHASE_AMOUNT("구매 금액은 로또 가격보다 많아야 합니다."),
    
    // 데이터 관련 에러
    NOT_FOUND_DATA("로또 티켓 데이터가 비었습니다.");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
