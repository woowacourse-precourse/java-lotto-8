package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        Set<Integer> numberSet = Set.copyOf(numbers);
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        if (numberSet.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public static Lotto makeLotto() {
       List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
       return new Lotto(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
