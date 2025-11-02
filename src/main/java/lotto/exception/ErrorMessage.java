package lotto.exception;

public enum ErrorMessage {

    // 로또 번호
    LOTTO_SIZE_INVALID("로또 번호는 6개여야 합니다."),
    LOTTO_RANGE_INVALID("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    LOTTO_DUPLICATED("로또 번호는 중복될 수 없습니다."),
    LOTTO_NULL("로또 번호 리스트가 null입니다."),

    // 입력
    INPUT_AMOUNT_INVALID("구입 금액은 1,000원 단위여야 합니다."),
    INPUT_NOT_NUMBER("숫자만 입력 가능합니다."),
    INPUT_DUPLICATED("당첨 번호와 보너스 번호는 중복될 수 없습니다."),
    INPUT_OUT_OF_RANGE("번호는 1부터 45 사이의 숫자여야 합니다."),
    INPUT_NOT_LOTTO_PATTERN("로또 입력 패턴에 어긋났습니다.");

    private final String message;
    private static final String PREFIX = "[ERROR] ";

    ErrorMessage(String message) {
        this.message = PREFIX + message;
    }

    @Override
    public String toString() {
        return message;
    }
}
