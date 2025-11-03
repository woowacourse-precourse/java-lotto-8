package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public static Lotto issue() {
        while (true) {
            try {
                return new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validate(List<Integer> numbers) {
        validateNumOfLotto(numbers);
        validateRangeof(numbers);
        validateRepetition(numbers);
    }

    private void validateRangeof(List<Integer> numbers) {
        for (int number : numbers) {
            validateRangeOf(number);
        }
    }

    private void validateRangeOf(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 범위를 벗어난 로또 번호 입니다.");
        }
    }

    private void validateRepetition(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR} 중복된 번호가 존재합니다.");
        }
    }

    private  void validateNumOfLotto(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
}
