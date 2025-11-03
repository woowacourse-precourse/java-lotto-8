package lotto.domain;

import java.util.HashSet;
import java.util.List;
import lotto.global.constant.LottoConstant;
import lotto.global.constant.message.ErrorMessage;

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
            throw new IllegalArgumentException(ErrorMessage.NUMBER_OUT_OF_RANGE.getText());
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstant.LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.getText());
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_LOTTO_NUMBER.getText());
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
