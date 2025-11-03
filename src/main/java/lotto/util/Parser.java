package lotto.util;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private static final String DELIMTER = ",";

    private Parser() {}

    public static int parseInteger(String rawInput) {
        int amount;
        try {
            amount = Integer.parseInt(rawInput);
        } catch (NumberFormatException e) {
//            throw new IllegalArgumentException(ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE.getMessage(
//                    1, 45));
            throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_A_NUMBER.getMessage());
        }
        return amount;
    }

    public static List<Integer> parseNumbers(String rawInput) {
        String[] parts = rawInput.split(DELIMTER);
        List<Integer> numbers = new ArrayList<>();

        for (String part : parts) {
            try {
                numbers.add(Integer.parseInt(part.trim()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_A_NUMBER.getMessage());
            }
        }
        return numbers;
    }
}
