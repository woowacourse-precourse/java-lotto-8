package lotto.domain;

import lotto.utils.NumberUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.LottoConstants.*;
import static lotto.LottoConstants.LOTTO_LENGTH;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = NumberUtils.sort(numbers); //오름차순 정렬
    }

    private void validate(List<Integer> numbers) {
        validateLottoSize(numbers);
        validateDuplicateNumber(numbers);
        numbers.forEach(Lotto::validateNumberInRange);
    }

    public int countWinningLottoMatches(WinningLotto winningLotto) {
        Set<Integer> numbersSet = new HashSet<>(numbers);
        return winningLotto.getNumbers().stream()
                .filter(numbersSet::contains)
                .mapToInt(number -> 1)
                .sum();
    }

    public boolean hasBonusNumberMatch(BonusNumber bonusNumber) {
        return numbers.contains(bonusNumber.getValue());
    }

    private static void validateLottoSize(List<Integer> numbers) {
        if(numbers == null || numbers.size() != LOTTO_LENGTH)
            throw new IllegalArgumentException(
                    String.format("[ERROR] 로또 번호는 %d개여야 합니다.", LOTTO_LENGTH)
            );
    }

    private static void validateNumberInRange(int number) {
        if(number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER)
            throw new IllegalArgumentException(
                    String.format("[ERROR] 로또 번호는 %d부터 %d 사이의 숫자여야 합니다.", MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER)
            );
    }

    private static void validateDuplicateNumber(List<Integer> numbers) {
        if(numbers.size() != new HashSet<>(numbers).size())
            throw new IllegalArgumentException(
                    String.format("[ERROR] %d개의 숫자는 모두 달라야 합니다.", LOTTO_LENGTH)
            );
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
