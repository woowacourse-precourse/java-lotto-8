package lotto.constant;

public enum ErrorMessage {

    INPUT_BLANK("입력값을 비워둘 수 없습니다."),
    NOT_NUMBER("숫자여야 합니다."),
    NOT_POSITIVE_NUMBER("양의 정수여야 합니다."),

    INVALID_PURCHASE_AMOUNT("구입 금액은 %d원 단위로만 입력할 수 있습니다."),

    INVALID_LOTTO_COUNT("로또 번호는 %d개여야 합니다."),
    DUPLICATE_NUMBER("로또 번호는 중복될 수 없습니다."),
    OUT_OF_RANGE_NUMBER("로또 번호는 %d 이상 %d 이하의 숫자여야 합니다."),

    DUPLICATE_BONUS_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    UTILITY_CLASS_INSTANTIATION_ERROR("유틸리티 클래스는 생성할 수 없습니다.");

    private static final String PREFIX = "[ERROR] ";

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage(Object... obj) {
        return PREFIX + message.formatted(obj);
    }
}
