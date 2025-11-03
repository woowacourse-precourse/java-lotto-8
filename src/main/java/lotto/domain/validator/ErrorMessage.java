package lotto.domain.validator;

public class ErrorMessage {
    public static final String INVALID_AMOUNT = "구입 금액은 1000원 단위의 양수여야 합니다.";
    public static final String INVALID_SIZE = "로또 번호는 6개여야 합니다.";
    public static final String INVALID_RANGE = "로또 번호는 1부터 45 사이여야 합니다.";
    public static final String DUPLICATE_NUMBER = "로또 번호에 중복이 있습니다.";
    public static final String DUPLICATE_BONUS = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private ErrorMessage() {}
}

