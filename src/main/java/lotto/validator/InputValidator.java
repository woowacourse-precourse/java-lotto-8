package lotto.validator;


import java.util.Arrays;
import java.util.List;
import lotto.constant.Constant;

public class InputValidator {
    private final String input;

    public InputValidator(String input) {
        this.input = input;
    }

    public InputValidator checkEmpty() {
        if (input.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return this;
    }

    public InputValidator checkNumeric(String errorMessage) {
        if (hasSeparator()) {
            checkNumbers(errorMessage);
        }

        if (!input.matches(Constant.NUMERIC_REGEX)) {
            throw new IllegalArgumentException(errorMessage);
        }
        return this;
    }

    public int asInt() {
        return Integer.parseInt(input);
    }

    public List<Integer> asListInt() {
        return Arrays.stream(input.split(Constant.SEPARATOR))
                     .map(String::trim)
                     .map(Integer::parseInt)
                     .toList();
    }


    private boolean hasSeparator() {
        return input.contains(Constant.SEPARATOR);
    }


    private void checkNumbers(String errorMessage) {
        List<String> numbers = Arrays.asList(input.split(Constant.SEPARATOR));

        numbers.forEach(num -> {
            if (!num.trim().matches(Constant.NUMERIC_REGEX)) {
                throw new IllegalArgumentException(errorMessage);
            }
        });
    }
}
