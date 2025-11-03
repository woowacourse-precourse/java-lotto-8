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

    public static final String PARSE_INT_INVALID = "정수 형식이 올바르지 않습니다.";
    public static final String INVALID_INPUT_FORMAT = "입력 형식이 올바르지 않습니다.";
    public static final String INVALID_PURCHASE_UNIT = "구입 금액은 1,000원 단위의 양수여야 합니다.";

    public static final String SERVICE_SUPPLIER_NULL = "서비스 생성 공급자는 null일 수 없습니다.";
    public static final String SERVICE_POLICY_NULL = "등수 판정 정책은 null일 수 없습니다.";
}
