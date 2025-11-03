package lotto.domain.winning;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

import java.util.*;

public class WinningLotto {
    private static final String WHITE_SPACE = " ";
    private static final String COMMA  = ",";
    private static final Integer LOTTO_SIZE = 6;
    private static final Integer LOTTO_MIN = 1;
    private static final Integer LOTTO_MAX = 45;

    private final List<Integer> numbers;

    public WinningLotto(String value) {
        validateNotBlank(value);
        validateNotContainsWhiteSpace(value);
        List<String> tokens = validateSize(value);
        List<Integer> numbers = convertToInt(tokens);
        validateNumberRange(numbers);
        validateIsDuplicates(numbers);
        this.numbers = numbers;
    }

    private void validateNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new LottoException(ExceptionMessage.WINNING_LOTTO_REQUIRED);
        }
    }

    private void validateNotContainsWhiteSpace(String value) {
        if (value.contains(WHITE_SPACE)) {
            throw new LottoException(ExceptionMessage.WINNING_LOTTO_CONTAINS_WHITE_SPACE);
        }
    }

    private List<String> validateSize(String value) {
        String[] tokens = value.split(COMMA);
        if (tokens.length != LOTTO_SIZE) {
            throw new LottoException(ExceptionMessage.WINNING_LOTTO_SIZE_IS_NOT_VALID);
        }

        return Arrays.asList(tokens);
    }

    private List<Integer> convertToInt(List<String> tokens) {
        List<Integer> numbers = tokens.stream()
                .map(token -> {
                    try {
                        return Integer.parseInt(token);
                    } catch (NumberFormatException e) {
                        throw new LottoException(ExceptionMessage.WINNING_LOTTO_NUMBER_IS_NOT_VALID);
                    }
                })
                .toList();

        return numbers;
    }

    private void validateNumberRange(List<Integer> numbers) {
        numbers.forEach(number -> {
            if (number < LOTTO_MIN || number > LOTTO_MAX) {
                throw new LottoException(ExceptionMessage.WINNING_LOTTO_NUMBER_RANGE_EXCEEDED);
            }
        });
    }

    private void validateIsDuplicates(List<Integer> numbers) {
        Set<Integer> numberSet = new HashSet<>(numbers);
        if (numberSet.size() != LOTTO_SIZE) {
            throw new LottoException(ExceptionMessage.WINNING_LOTTO_NUMBER_IS_DUPLICATED);
        }
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }
}
