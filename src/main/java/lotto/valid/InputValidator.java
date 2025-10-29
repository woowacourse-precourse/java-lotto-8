package lotto.valid;


import lotto.valid.error.ErrorMessage;

public final class InputValidator {

    private InputValidator() {}

    public static int parsePositiveInt(String raw) {
        if (raw == null) {
            throw ErrorMessage.INVALID_AMOUNT.exception();
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw ErrorMessage.INVALID_AMOUNT.exception();
        }
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c < '0' || c > '9') {
                throw ErrorMessage.INVALID_AMOUNT.exception();
            }
        }
        return Integer.parseInt(trimmed);
    }
}