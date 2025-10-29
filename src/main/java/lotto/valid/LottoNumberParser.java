package lotto.valid;


import lotto.valid.error.ErrorMessage;

import java.util.ArrayList;
import java.util.List;

public final class LottoNumberParser {

    private LottoNumberParser() {}

    public static List<Integer> parseLottoNumbers(String raw) {
        if (raw == null) {
            throw ErrorMessage.INVALID_NUMBER_COUNT.exception();
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw ErrorMessage.INVALID_NUMBER_COUNT.exception();
        }

        String[] tokens = trimmed.split(",");
        List<Integer> result = new ArrayList<>();

        for (String token : tokens) {
            String part = token.trim();
            if (part.isEmpty()) {
                throw ErrorMessage.INVALID_NUMBER_RANGE.exception();
            }
            int value = parseOne(part);
            result.add(value);
        }

        return result;
    }

    private static int parseOne(String part) {
        for (int i = 0; i < part.length(); i++) {
            char c = part.charAt(i);
            if (c < '0' || c > '9') {
                throw ErrorMessage.INVALID_NUMBER_RANGE.exception();
            }
        }
        int value = Integer.parseInt(part);
        if (value < 1 || value > 45) {
            throw ErrorMessage.INVALID_NUMBER_RANGE.exception();
        }
        return value;
    }
}