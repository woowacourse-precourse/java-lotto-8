package lotto.parser;

import java.util.Arrays;
import java.util.List;
import lotto.validator.InputStringValidator;

public class NumberExtractor implements Extractor<String, List<Integer>> {
    private static final String DEFAULT_DELIMITER = ",";

    @Override
    public List<Integer> extract(final String input) {
        InputStringValidator.getInstance().validate(input);

        return Arrays.stream(input.split(DEFAULT_DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
