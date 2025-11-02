package lotto;

import java.util.List;

public final class Lotto {

    private static final int SIZE = 6;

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
        if (numbers == null) {
            throw new IllegalArgumentException(LOTTO_NULL_ERROR.getMessage());
        }

        if (numbers.size() != SIZE) {
            throw new IllegalArgumentException(LOTTO_NUMS_INAPPROPRIATE_ERROR.getMessage());
        }

        if (new HashSet<>(numbers).size() != SIZE) {
            throw new IllegalArgumentException(LOTTO_NUMS_DUPLICATED_ERROR.getMessage());
        }
    }

    // TODO: 추가 기능 구현
}
