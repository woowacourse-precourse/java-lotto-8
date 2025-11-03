package lotto.domain;

import java.util.HashSet;
import java.util.List;

import static lotto.LottoConstants.*;
import static lotto.LottoConstants.LOTTO_LENGTH;

public class WinningLotto {
    private final List<Integer> numbers;

    public WinningLotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateWinningLottoSize(numbers);
        validateDuplicateNumber(numbers);
        numbers.forEach(WinningLotto::validateNumberInRange);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private static void validateWinningLottoSize(List<Integer> numbers) {
        if(numbers == null || numbers.size() != LOTTO_LENGTH)
            throw new IllegalArgumentException(
                    String.format("[ERROR] 당첨 번호는 %d개여야 합니다.", LOTTO_LENGTH)
            );
    }

    private static void validateNumberInRange(int number) {
        if(number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER)
            throw new IllegalArgumentException(
                    String.format("[ERROR] 당첨 번호는 %d부터 %d 사이의 숫자여야 합니다.", MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER)
            );
    }

    private static void validateDuplicateNumber(List<Integer> numbers) {
        if(numbers.size() != new HashSet<>(numbers).size())
            throw new IllegalArgumentException(
                    String.format("[ERROR] %d개의 숫자는 모두 달라야 합니다.", LOTTO_LENGTH)
            );
    }
}
