package lotto.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 하나의 로또 번호 묶음을 저장하는 클래스입니다.
 * <p>
 * 생성 시점에 번호의 개수, 중복 여부, 그리고 1-45 범위에 존재하는지 유효성을 검증합니다.
 * 번호는 생성 후 항상 오름차순으로 정렬된 상태를 유지합니다.
 */
public class Lotto {
    private final List<Integer> numbers;

    /**
     * Lotto 객체를 생성합니다.
     * <p>
     * 입력된 번호의 유효성을 검증하며, 유효한 경우 번호를 오름차순으로 정렬하여 저장합니다.
     *
     * @param numbers 로또 번호 6개가 담긴 리스트.
     * @throws IllegalArgumentException 번호가 6개가 아니거나, 중복이 있거나, 1부터 45까지의 범위를 벗어날 경우.
     */
    public Lotto(List<Integer> numbers) {
        validate(numbers);

        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        sortedNumbers.sort(Comparator.naturalOrder());

        this.numbers = sortedNumbers;
    }

    /**
     * 로또 번호의 유효성을 검증합니다.
     *
     * @param numbers 검증할 로또 번호 리스트.
     * @throws IllegalArgumentException 번호 개수, 중복, 범위 중 하나라도 유효하지 않을 경우.
     */
    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 입력 번호에 중복된 숫자가 있습니다.");
        }

        if (!isNumbersInRange(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    /**
     * 현재 로또 번호와 당첨 번호 간의 일치하는 개수를 계산하여 반환합니다.
     *
     * @param winningLotto 비교할 당첨 로또 객체.
     * @return 일치하는 번호의 총 개수.
     */
    public int countMatches(Lotto winningLotto) {
        long matchCount = this.numbers.stream()
                .filter(winningLotto::contains)
                .count();
        return (int) matchCount;
    }

    /**
     * 현재 로또가 주어진 번호를 포함하고 있는지 확인합니다.
     *
     * @param number 확인할 번호.
     * @return 포함하고 있다면 true, 그렇지 않다면 false를 반환합니다.
     */
    public boolean contains(int number) {
        return this.numbers.contains(number);
    }

    /**
     * 로또 번호가 1부터 45 사이의 유효한 범위에 속하는지 검증합니다.
     *
     * @param numbers 검증할 로또 번호 리스트.
     * @return 모든 번호가 범위 내에 있다면 true, 하나라도 벗어나면 false를 반환합니다.
     */
    private boolean isNumbersInRange(List<Integer> numbers) {
        for(Integer number : numbers) {
            if(number < 1 || number > 45) {
                return false;
            }
        }
        return true;
    }

    public List<Integer> getNumbers() {
        return this.numbers;
    }
}
