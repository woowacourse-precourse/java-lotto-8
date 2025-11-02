package lotto;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    /**
     * 로또 번호 정렬 및 방어적 복사
     *
     * @param numbers
     */
    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> copy = new ArrayList<>(numbers);
        copy.sort(Comparator.naturalOrder());
        this.numbers = List.copyOf(copy);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
}
