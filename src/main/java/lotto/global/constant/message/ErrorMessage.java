package lotto.global.constant.message;

public enum ErrorMessage {
    INVALID_LOTTO_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    NUMBER_OUT_OF_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("[ERROR] 로또 번호는 중복되지 않아야 합니다."),
    DUPLICATE_BONUS_NUMBER("[ERROR] 보너스 번호가 당첨 번호와 중복되지 않아야 합니다."),
    NEGATIVE_OR_ZERO_AMOUNT("[ERROR] 금액은 양수여야 합니다."),
    INVALID_PURCHASE_AMOUNT("[ERROR] 금액은 1000원 단위여야 합니다."),
    EMPTY_INPUT("[ERROR] 입력값은 비어있지 않아야 합니다."),
    NON_NUMERIC_INPUT("[ERROR] 입력값은 정수여야 합니다.");


    private final String text;

    ErrorMessage(String text)  {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}

