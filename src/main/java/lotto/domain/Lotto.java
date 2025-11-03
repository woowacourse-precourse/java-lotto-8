package lotto.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.util.Constants.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        // 중복 검사
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 중복될 수 없습니다.");
        }

        // 범위 검사
        for (Integer number : numbers) {
            validateNumberRange(number);
        }
    }

    // TODO: 추가 기능 구현
    private void validateNumberRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(
                    ERROR_PREFIX + "로또 번호는 " + MIN_LOTTO_NUMBER + "부터 " + MAX_LOTTO_NUMBER + " 사이의 숫자여야 합니다.");
        }
    }

    /**
     * 이 로또가 당첨 번호와 비교하여 몇 등인지(Rank) 반환
     * @param winningLotto (1등 번호 + 보너스 번호 객체)
     * @return Rank Enum (FIRST, SECOND, ..., MISS)
     */
    public Rank compare(WinningLotto winningLotto) {
        // 1. 몇 개 일치하는지 계산
        int matchCount = countMatches(winningLotto.getWinningNumbers());

        // 2. 내 번호에 보너스 번호가 있는지 계산
        boolean hasBonus = containsNumber(winningLotto.getBonusNumber());

        return Rank.valueOf(matchCount, hasBonus);
    }

    // 당첨 번호 6개와 몇 개 일치하는지 계산
    private int countMatches(Lotto winningNumbers) {
        return (int) numbers.stream()
                .filter(winningNumbers::containsNumber)
                .count();
    }

    public boolean containsNumber(int number) {
        return numbers.contains(number);
    }

    public List<Integer> getNumbers() {
        List<Integer> sortedNumbers = new java.util.ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        return Collections.unmodifiableList(sortedNumbers);
    }
}
