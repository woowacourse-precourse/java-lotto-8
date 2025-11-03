package lotto;

import java.util.Arrays;
import java.util.List;

public class WinningLotto {

    private final Lotto numbers;
    private final int bonusNumber;

    private WinningLotto(Lotto numbers, int bonusNumber) {
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto parse(String winningNumbersInput, int bonusNumber) {
        List<Integer> numbers = parseNumbers(winningNumbersInput);
        validateSize(numbers);
        Lotto winningLotto = new Lotto(numbers);
        validateBonus(bonusNumber, numbers);
        return new WinningLotto(winningLotto, bonusNumber);
    }

    public Lotto getNumbers() {
        return numbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    public boolean hasBonusNumber(int number) {
        return bonusNumber == number;
    }

    private static List<Integer> parseNumbers(String winningNumbersInput) {
        return Arrays.stream(winningNumbersInput.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != Lotto.LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private static void validateBonus(int bonusNumber, List<Integer> winningNumbers) {
        if (bonusNumber < Lotto.MIN || bonusNumber > Lotto.MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복되면 안 됩니다.");
        }
    }
}