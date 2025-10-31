package lotto;

import java.util.List;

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
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public Integer checkLotto(Lotto lotto, List<Integer> prizeNumbers) {
        int matchCount = 0;
        for(int lottoNumber : lotto.numbers) {
           if(prizeNumbers.contains(lottoNumber)) matchCount++;
        }
        return matchCount;
    }

    // TODO: 추가 기능 구현
}
