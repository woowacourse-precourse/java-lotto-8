package domain;

import java.util.*;

import static domain.DomainError.*;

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

    /**
     * 당첨 로또에 포함된 번호의 수 반환
     *
     * @param winningLotto
     * @return
     */
    public int retainAll(Lotto winningLotto) {
        return (int) numbers.stream()
                .filter(winningLotto::contains)
                .count();
    }

    /**
     * 해당 번호 포함 여부 반환
     *
     * @param number
     * @return
     */
    public boolean contains(int number) {
        return numbers.contains(number);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Lotto lotto = (Lotto) object;
        return Objects.equals(numbers, lotto.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
