package lotto.interfaces.adapter.outbound;

public enum ErrorMessages {
    LOTTO_NUMBERS_LENGTH_MESSAGE("로또 번호는 6개여야 합니다."),
    LOTTO_NUMBERS_DUPLICATE_MESSAGE("중복된 번호가 있습니다");
    private String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    private static final String DEFAULT_MESSAGE = "[ERROR] ";


    public String formatObject(Object... obj) {
        return DEFAULT_MESSAGE.concat(message.formatted(obj));
    }
}
