package lotto.constants;

public class ErrorMessages {
    private ErrorMessages() {}

    public static final String NULL_NUMBERS = "로또 번호는 null일 수 없습니다.";
    public static final String SIZE_INVALID = "로또 번호는 6개여야 합니다.";
    public static final String RANGE_INVALID = "로또 번호는 1 ~ 45 사이여야 합니다";
    public static final String DUPLICATED = "중복된 번호가 존재합니다";

    public static final String BONUS_RANGE_INVALID = "보너스 번호는 1 ~ 45 사이여야 합니다.";
    public static final String BONUS_DUPLICATED = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    public static final String TICKETS_NULL = "티켓 목록은 null일 수 없습니다.";
    public static final String SUPPLIER_NULL = "로또 생성기는 null일 수 없습니다.";
    public static final String COUNT_NEGATIVE = "생성 개수는 0 이상이어야 합니다.";
}
