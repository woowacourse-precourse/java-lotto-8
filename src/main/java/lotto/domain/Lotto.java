package lotto.domain;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.exception.ErrorMessage;
import lotto.util.LottoNumberValidator;
import lotto.util.StringNullValidator;

public class Lotto {
    public static final int LOTTO_SIZE = 6;
    private static final String LOTTO_NUMBER_DELIMITER = ",";
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted().toList();
    }

    public static Lotto from(String input) {
        StringNullValidator.validateNull(input, ErrorMessage.ERROR_LOTTO_NOT_NULL);
        List<Integer> numbers;
        try {
            numbers = Arrays.stream(input.split(LOTTO_NUMBER_DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_NOT_NUMBER);
        }

        return new Lotto(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int countMatches(Lotto other) {
        return (int) other.getNumbers().stream()
                .filter(this::contains)
                .count();
    }

    private void validate(List<Integer> numbers) {
        validateNumberSize(numbers);
        validateDuplicatedNumber(numbers);
        validateNumberRange(numbers);
    }

    public boolean contains(int number) {
        return this.numbers.contains(number);
    }

    private static void validateNumberSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_INVALID_SIZE);
        }
    }

    private static void validateDuplicatedNumber(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_DUPLICATE);
        }
    }

    private static void validateNumberRange(List<Integer> numbers) {
        for (int number : numbers) {
            LottoNumberValidator.validateLottoNumberRange(number);
        }
    }
}
