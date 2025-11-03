package lotto;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import camp.nextstep.edu.missionutils.Randoms;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 비어있을 수 없습니다.");
        }

        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        Set<Integer> unique = numbers.stream().collect(Collectors.toSet());
        if (unique.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복이 있습니다.");
        }

        boolean allInRange = numbers.stream().allMatch(n -> n >= 1 && n <= 45);
        if (!allInRange) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
        }
    }

    public List<Integer> generateRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public List<Integer> getSortedNumbers() {
        return numbers.stream().sorted().toList();
    }
}
