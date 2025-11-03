package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class LottoNumbersSplitter {

    private static final String DELIMITER = ",";
    private static final int KEEP_EMPTY_TOKENS = -1;

     public static List<String> splitLottoNumber(String input) {
        return Arrays.asList(
            input.split(Pattern.quote(DELIMITER), KEEP_EMPTY_TOKENS)
        );
    }
}
