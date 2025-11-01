package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

        if(new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 동일한 로또 숫자가 존재합니다.");
        }
    }


    public MatchingCount getMatchingCount(List<Integer> winningNumbers, int bonusNumber) {
        Set<Integer> lottoNumber = new HashSet<>(numbers);
        Set<Integer> winningNumber = new HashSet<>(winningNumbers);
        lottoNumber.retainAll(winningNumber);
        return MatchingCount.from(lottoNumber.size(), numbers.contains(bonusNumber));
    }

    public String getLottoNumbers() {
        return numbers.stream().map(Object::toString).collect(Collectors.joining(", "));
    }
}
