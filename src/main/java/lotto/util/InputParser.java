package lotto.util;

import lotto.util.ErrorMessage;
import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public static int parseToInt(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_A_NUMBER.getMessage());
        }
    }

    public static List<Integer> parseCsvToInts(String rawCsv) {
        String[] tokens = rawCsv.split(",");
        List<Integer> result = new ArrayList<>(tokens.length);

        for (String token : tokens) {
            result.add(parseCsvToken(token));
        }
        return result;
    }

    private static int parseCsvToken(String token) {
        String trimmed = token.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CSV_FORMAT.getMessage());
        }
        try {
            return parseToInt(trimmed);
        } catch (IllegalArgumentException e) {
            if (ErrorMessage.NOT_A_NUMBER.getMessage().equals(e.getMessage())) {
                throw e;
            }
            throw new IllegalArgumentException(ErrorMessage.INVALID_CSV_FORMAT.getMessage());
        }
    }
}
