package lotto;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortNumbers(numbers); // <--- 필수 수정
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicates(numbers);
    }

    // (기존) 로또 번호 개수 검증
    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // (추가) 로또 번호 범위(1~45) 검증
    private void validateRange(List<Integer> numbers) {
        boolean outOfRange = numbers.stream()
                .anyMatch(number -> number < MIN_NUMBER || number > MAX_NUMBER);
        if (outOfRange) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN_NUMBER + "부터 " + MAX_NUMBER + " 사이의 숫자여야 합니다.");
        }
    }

    // (추가) 로또 번호 중복 검증
    private void validateDuplicates(List<Integer> numbers) {
        Set<Integer> distinctNumbers = Set.copyOf(numbers);
        if (distinctNumbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    // (추가) 로또 번호 정렬
    private List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream().sorted().collect(Collectors.toList());
    }

    // ---------------------------------------------------------------------
    // TODO: 추가 기능 구현 (countMatches, contains, toString, getNumbers)

    public int countMatches(Lotto winningLotto) {
        long matchCount = this.numbers.stream()
                .filter(winningLotto.numbers::contains)
                .count();
        return (int) matchCount;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}