package lotto.exception;

public enum ErrorMessage {
    INVALID_LOTTO_SIZE("로또 번호는 %d개여야 합니다."),
    DUPLICATE_LOTTO_NUMBERS("로또 번호는 중복될 수 없습니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호는 %d부터 %d 사이의 숫자여야 합니다."),

    INVALID_PURCHASE_AMOUNT_UNIT("구입 금액은 %d원 단위여야 합니다."),
    INVALID_PURCHASE_AMOUNT_MINIMUM("구입 금액은 %d원 이상이어야 합니다."),
    INVALID_INPUT_TYPE_NOT_NUMERIC("입력은 숫자여야 합니다."),

    DUPLICATE_BONUS_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    INVALID_NUMBER_FORMAT("올바른 숫자 형식이 아닙니다.");


    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    /**
     * 오류 메시지에 인자를 받아 완성된 메시지를 반환합니다.
     * @param args 메시지 포맷에 필요한 인자
     * @return "[ERROR] " 접두사가 붙은 최종 오류 메시지
     */
    public String getMessage(Object... args) {
        return PREFIX + String.format(message, args);
    }
}
