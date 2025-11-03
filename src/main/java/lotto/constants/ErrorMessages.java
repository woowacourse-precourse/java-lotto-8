package lotto.constants;

public class ErrorMessages {
    private ErrorMessages() {}

    public static final String NULL_NUMBERS = "로또 번호는 null일 수 없습니다.";
    public static final String SIZE_INVALID = "로또 번호는 6개여야 합니다.";
    public static final String RANGE_INVALID = "로또 번호는 1 ~ 45 사이여야 합니다";
    public static final String DUPLICATED = "중복된 번호가 존재합니다";

    public static final String BONUS_RANGE_INVALID = "보너스 번호는 1 ~ 45 사이여야 합니다.";
    public static final String BONUS_DUPLICATED = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
}
