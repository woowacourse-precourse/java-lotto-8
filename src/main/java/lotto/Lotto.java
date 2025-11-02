package lotto;

import java.util.*;

/**
 * Lotto 클래스
 * - 로또 번호를 검증하고, 당첨 번호와 일치하는 갯수를 계산한다.
 */
public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers);
    }

    /**
     * 로또 번호 유효성 검사
     */
    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }

        for (int num : numbers) {
            if (num < 1 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
            }
        }
    }

    /**
     * 로또 번호 리스트 반환
     */
    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    /**
     * 당첨 번호와 일치하는 숫자 개수 반환
     */
    public int countMatches(List<Integer> winningNumbers) {
        int count = 0;
        for (int num : numbers) {
            if (winningNumbers.contains(num)) {
                count++;
            }
        }
        return count;
    }
}
