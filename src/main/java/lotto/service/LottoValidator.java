package lotto.service;

import java.util.Arrays;
import java.util.List;

public class LottoValidator {

    private static final String DELIMITER = ",";
    private static final String REGEX = "^[0-9]+$";

    public List<Integer> validateLottoNumber(String inputNumbers) {
        validateComma(inputNumbers);
        String[] inputValues = inputNumbers.split(DELIMITER);
        validateLength(inputValues);
        validateNumber(inputValues);
        int[] numbers = parsingInputValue(inputValues);
        validateNumberRange(numbers);
        validateDistinctNumber(numbers);
        return Arrays.stream(numbers)
                .boxed()
                .toList();
    }

    private static void validateDistinctNumber(int[] numbers) {
        long distinctCount = Arrays.stream(numbers)
                .distinct()
                .count();
        if (distinctCount != numbers.length) {
            throw new IllegalArgumentException("[ERROR] 중복된 숫자가 있습니다.");
        }
    }

    private static int[] parsingInputValue(String[] inputValues) {
        return Arrays.stream(inputValues)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    private static void validateNumberRange(int[] numbers) {
        for (int number : numbers) {
            if (number > 45 || number < 1) {
                throw new IllegalArgumentException("[ERROR] 로또 번호의 숫자 범위는 1~45까지입니다.");
            }
        }
    }

    private static void validateNumber(String[] numbers) {
        for (String number : numbers) {
            if (!number.matches(REGEX)) {
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 형식이 있습니다.");
            }
        }
    }

    private static void validateLength(String[] numbers) {
        if (numbers.length != 6) {
            throw new IllegalArgumentException("[ERROR] 요소의 개수는 6개여야 합니다.");
        }
    }

    private static void validateComma(String lottoNumber) {
        if (lottoNumber.startsWith(DELIMITER) || lottoNumber.endsWith(DELIMITER)) {
            throw new IllegalArgumentException("[ERROR] 쉼표(,)는 처음이나 끝에 올 수 없습니다.");
        }
        if (lottoNumber.contains(DELIMITER + DELIMITER)) {
            throw new IllegalArgumentException("[ERROR] 쉼표(,)는 연속으로 올 수 없습니다.");
        }
    }
}
