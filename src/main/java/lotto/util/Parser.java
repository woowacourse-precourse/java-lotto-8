package lotto.util;

import java.util.ArrayList;
import java.util.List;

public final class Parser {
    private Parser() {}

    public static int toIntStrict(String s, String errorMsg) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMsg);
        }
    }

    public static List<Integer> csvToIntList(String csv, String errorMsgPerToken) {
        String[] tokens = csv.split("\\s*,\\s*");
        List<Integer> out = new ArrayList<>(tokens.length);
        for (String t : tokens) {
            if (t.isEmpty()) {
                throw new IllegalArgumentException(errorMsgPerToken);
            }
            out.add(toIntStrict(t, errorMsgPerToken));
        }
        return out;
    }
}
