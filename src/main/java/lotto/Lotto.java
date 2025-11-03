package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.Random;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public Lotto() {
        this(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }

    private void validate(List<Integer> numbers) {
        /*
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        if (numbers.stream().distinct().count() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호가 있습니다.");
        }
         */
        Validation.validateHasSixNumbers(numbers);
        Validation.validateIsAllUnique(numbers);
        Validation.validateIsAllInRange(numbers);
    }

    public List<Integer> getSortedLottoNumbers() {
        List<Integer> sortedLottoNumbers = numbers.stream()
                .sorted()
                .toList();
        return sortedLottoNumbers;
    }

    public String getLottoNumbersToString() {
        return getSortedLottoNumbers().toString();
    }

    public int countMatchingNumbers(List<Integer> winningNumbers) {
        return (int) numbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }
}
