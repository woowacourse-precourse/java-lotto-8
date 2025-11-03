package lotto.validator;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class LottoValidator {
    public static void validateLottoNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (!isNumberInRange(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (!isUnique(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복이 불가능합니다.");
        }
    }

    public static void validateMoney(int amount) {
        int lottoPrice = 1000;
        if (amount < lottoPrice) {
            throw new IllegalArgumentException("[ERROR] 로또는 최소 1000원부터입니다.");
        }
        if (amount % lottoPrice != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000원 단위입니다.");
        }
    }

    public static void validateWinningNumbers(Set<Integer> winningNumbers) {
        for (Integer winningNumber : winningNumbers) {
            requireRange(winningNumber);
        }

        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    public static void validateWinningAndBonusNumbers(Set<Integer> winningNumbers, int winningBonusNumber) {
        for (int n : winningNumbers) {
            requireRange(n);
        }
        requireRange(winningBonusNumber);

        if (winningNumbers.contains(winningBonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호와 보너스 번호는 동일할 수 없습니다.");
        }
    }

    public static void requireRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static boolean isNumberInRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < 1 || n > 45) {
                return false;
            }
        }
        return true;
    }

    private static boolean isUnique(List<Integer> numbers) {
        return new TreeSet<>(numbers).size() == 6;
    }
}
