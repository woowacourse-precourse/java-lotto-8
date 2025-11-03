package lotto.common;

public enum ErrorMessage {
    INVALID_BUDGET_FORMAT("로또 구입 금액은 숫자 형태여야합니다."),
    BUDGET_POSITIVE("로또 구입 금액은 0원보다 커야합니다."),
    BUDGET_UNIT("로또 구입 금액은 1000원 단위여야 합니다."),
    INVALID_WINNING_NUMBER_FORMAT("잘못된 당첨번호 형식입니다."),
    WINNING_COUNT("당첨 번호의 개수는 6개여야 합니다."),
    WINNING_RANGE("당첨 번호의 범위는 1~45입니다."),
    WINNING_DUPLICATED("당첨번호는 중복될 수 없습니다."),
    INVALID_BONUS_NUMBER_FORMAT("잘못된 보너스 번호 형식입니다."),
    BONUS_DUPLICATED("보너스 번호는 당첨번호와 중복될수 없습니다."),
    BONUS_RANGE("보너스 번호 범위는 1~45 사이여야합니다."),
    LOTTO_SIZE("로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_DUPLICATED("[ERROR] 로또 번호는 중복될 수 없습니다."),
    LOTTO_NUMBER_SIZE("[ERROR] 로또 번호는 6개여야 합니다.");

    private static final String PREFIX= "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX+message;
    }
}
