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
        try {
            String[] tokens = rawCsv.split(",");
            List<Integer> result = new ArrayList<>();
            for (String t : tokens) {
                if (t == null || t.isBlank()) {
                    throw new IllegalArgumentException(ErrorMessage.INVALID_CSV_FORMAT.getMessage());
                }
                result.add(parseToInt(t.trim()));
            }
            return result;
        } catch (IllegalArgumentException e) {
            if (ErrorMessage.NOT_A_NUMBER.getMessage().equals(e.getMessage())
                    || ErrorMessage.INVALID_CSV_FORMAT.getMessage().equals(e.getMessage())) {
                throw e;
            }
            throw new IllegalArgumentException(ErrorMessage.INVALID_CSV_FORMAT.getMessage());
        }
    }
}
