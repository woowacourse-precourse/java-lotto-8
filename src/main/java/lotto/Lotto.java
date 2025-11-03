package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
        Set<Integer> numSet = new HashSet<>(numbers);
        if(numbers.size() != numSet.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호는 허용되지 않습니다.");
        }
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public Rank checkLotto(List<Integer> prizeNumbers, int bonusNumber) {
        int matchCount = 0;
        boolean inBonusNumber = numbers.contains(bonusNumber);
        for(int lottoNumber : numbers) {
           if(prizeNumbers.contains(lottoNumber)) matchCount++;
        }
        return Rank.of(matchCount, inBonusNumber);
    }
}
