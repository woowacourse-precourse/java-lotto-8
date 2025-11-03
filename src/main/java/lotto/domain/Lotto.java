package lotto.domain;

import java.util.HashSet;
import java.util.List;
import lotto.global.constant.LottoConstant;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        numbers.forEach(this::validateRange);
        validateSize(numbers);
        validateDuplicate(numbers);
    }

    private void validateRange(int number) {
        if (number < LottoConstant.MIN_LOTTO_NUMBER || number > LottoConstant.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstant.LOTTO_NUMBER_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되지 않아야 합니다.");
        }
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public long getMatchCount(Lotto winnerLotto) {
        return numbers.stream()
                .filter(winnerLotto::contains)
                .count();
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
