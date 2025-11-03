package lotto.util;

import java.util.Arrays;

public class Parser {
    private static final String DELIMITER = ",";

    public static String[] parserByComma(String input) {
        String [] parsedInput = input.split(DELIMITER);
        Arrays.stream(parsedInput)
                .forEach(value -> validateIsBlank(value));
        return parsedInput;
    }

    static private void validateIsBlank(String input) {
        if(input.isBlank()) {
            throw new ParserError(ParserError.NOT_VALID_FORMAT);
        }
    }

}
