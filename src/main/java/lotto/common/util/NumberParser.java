package lotto.common.util;

import static lotto.common.constants.LottoConstant.DELEMITER;

import java.util.ArrayList;
import java.util.List;

public final class NumberParser {

    private NumberParser() {}

    public static List<Integer> parseNumbers(String numbers) {
        String[] parts = numbers.split(DELEMITER);

        return trimAndParse(parts);
    }

    private static List<Integer> trimAndParse(String[] parts) {
        List<Integer> result = new ArrayList<>();
        for (String part : parts) {
            String token = part.trim();
            result.add(Integer.parseInt(token));
        }

        return result;
    }
}
