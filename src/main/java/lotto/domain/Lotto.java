package lotto.domain;

import lotto.view.Message;

import java.util.*;
import java.util.stream.Collectors;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
        this.numbers = sortNumbers(numbers);
    }

    // 문자열을 받아 Lotto 객체를 생성하는 정적 팩토리 메서드
    public static Lotto from(String inputNumbers) {
        List<Integer> numbers = parseNumbers(inputNumbers);
        return new Lotto(numbers);
    }

    public int countMatches(Lotto other) {
        return (int) this.numbers.stream()
                .filter(other.numbers::contains)
                .count();
    }

    public boolean contains(int number) {
        return this.numbers.contains(number);
    }

    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    private static List<Integer> parseNumbers(String inputNumbers) {
        try {
            return Arrays.stream(inputNumbers.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Message.INPUT_TYPE_NUMBER_ERROR.getMessage());
        }
    }

    public void validateRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(Message.LOTTO_NUMBER_RANGE_ERROR.getMessage());
            }
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(Message.INPUT_NUMBER_OF_LOTTO_ERROR.getMessage());
        }
    }

    private void validateDuplication(final List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(Message.INPUT_NUMBER_DUPLICATION_ERROR.getMessage());
        }
    }

    private List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream()
                .sorted()
                .toList();
    }
}
