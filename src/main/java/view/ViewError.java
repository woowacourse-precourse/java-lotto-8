package view;

/**
 * 뷰 예외 메시지를 관리하는 열거 타입
 */
public enum ViewError {
    PURCHASE_AMOUNT_ERROR("[ERROR] 1,000원 단위로 입력해주세요."),
    LOTTO_NUMS_INAPPROPRIATE_ERROR("[ERROR] 로또 번호는 6개여야 합니다."),
    BONUS_NUM_INAPPROPRIATE_ERROR("[ERROR] 로또 번호 1이상 45 이하여야 합니다.");

    private final String message;

    ViewError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
