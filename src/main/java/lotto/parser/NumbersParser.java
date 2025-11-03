package lotto.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NumbersParser {

    public static List<Integer> parse(String numbersInput) {
        List<String> split = splitByComma(numbersInput);
        validateNumbers(split);
        return convertToNumbers(split);
    }

    public static void validateNumbers(List<String> split) {
        for (String token : split) {
            try {
                Integer.parseInt(token);
            }
            catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 공백없이 콤마로 구분되며 1부터 45 사이의 자연수여야 합니다.");
            }
        }
    }

    public static List<String> splitByComma(String input) {
        return Arrays.asList(input.split(","));
    }

    public static List<Integer> convertToNumbers(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();

        for(String token : tokens) {
            int number = Integer.parseInt(token);
            if(number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
            numbers.add(number);
        }

        return numbers;
    }
}
