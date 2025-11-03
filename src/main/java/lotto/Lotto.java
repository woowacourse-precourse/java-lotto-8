package lotto;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;
    private static final int SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 로또 번호 리스트가 null 일 수 없습니다.");
        }
        if (numbers.size() != SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (hasNull(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 null 이 포함될 수 없습니다.");
        }
        if (outOfRange(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (hasDuplicate(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private boolean hasNull(List<Integer> numbers) {
        return numbers.stream().anyMatch(Objects::isNull);
    }

    private boolean outOfRange(List<Integer> numbers) {
        return numbers.stream().anyMatch(n -> n < MIN || n > MAX);
    }

    private boolean hasDuplicate(List<Integer> numbers) {
        return numbers.stream().collect(Collectors.toSet()).size() != SIZE;
    }

    private List<Integer> sorted(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return copy;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

    // TODO: 추가 기능 구현
}
