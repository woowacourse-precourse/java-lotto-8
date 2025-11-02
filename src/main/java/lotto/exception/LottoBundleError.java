package lotto.exception;

public enum LottoBundleError {
    LOTTO_BUNDLE_NULL_INVALID("[ERROR] 로또 번들은 null일 수 없습니다.");

    private final String message;

    LottoBundleError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
