package lotto.domain;

import lotto.common.LottoRank;

import java.util.Comparator;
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

    // TODO: 추가 기능 구현
    public LottoRank calculateLottoRank(List<Integer> winningNumbers, int bonusNumber) {
        int matchingNumberCount = 0;
        boolean bonusNumberMatched = false;
        for(Integer number : numbers) {
            if(winningNumbers.contains(number)) {
                matchingNumberCount++;
            }
            if(bonusNumber == number) {
                bonusNumberMatched = true;
            }
        }
        return LottoRank.decideRank(matchingNumberCount, bonusNumberMatched);
    }

    public List<Integer> getNumbers() {
        return this.numbers;
    }

    // 수정 필요함
    public List<Integer> getNumbersASC() {
        List<Integer> copy = List.copyOf(this.numbers);
        copy.sort(Comparator.naturalOrder());
        return copy;
    }
}
