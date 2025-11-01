package lotto;

import lotto.domain.LottoConfig;

import java.util.Comparator;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> sortedNumbers = new java.util.ArrayList<>(numbers);
        sortedNumbers.sort(java.util.Comparator.naturalOrder());
        this.numbers = sortedNumbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LottoConfig.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("[ERROR] 로또 번호는 %d개여야 합니다.", LottoConfig.LOTTO_NUMBER_COUNT));
        }

        long distinctCount = numbers.stream().distinct().count();
        if (distinctCount != LottoConfig.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
        }

        for (int num : numbers) {
            if (num < LottoConfig.MIN_LOTTO_NUMBER || num > LottoConfig.MAX_LOTTO_NUMBER) {
                throw new IllegalArgumentException(String.format("[ERROR] 로또 번호는 %d부터 %d 사이의 숫자여야 합니다.", LottoConfig.MIN_LOTTO_NUMBER, LottoConfig.MAX_LOTTO_NUMBER));
            }
        }
    }

    // TODO: 추가 기능 구현
    @Override
    public String toString() {
        return numbers.toString();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
