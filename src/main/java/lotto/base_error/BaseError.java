package lotto.base_error;

public class BaseError extends IllegalArgumentException {
    public static final String BASE_ERROR_MESSAGE = "[ERROR] ";

    public BaseError(String message, Object... args) {
        super(BASE_ERROR_MESSAGE + String.format(message, args));
    }

}

