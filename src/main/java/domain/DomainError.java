package domain;

/**
 * 도메인 예외 메시지를 관리하는 열거 타입
 */
public enum DomainError {
    LOTTO_NULL_ERROR("[ERROR] 로또가 null 입니다."),
    LOTTO_NUMS_INAPPROPRIATE_ERROR("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_NUMS_DUPLICATED_ERROR("[ERROR] 로또 번호는 중복될 수 없습니다."),
    LOTTOS_NULL_ERROR("[ERROR] 로또 리스트가 null 입니다.");

    private final String message;

    DomainError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
