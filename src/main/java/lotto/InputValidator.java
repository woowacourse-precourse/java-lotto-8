package lotto;

import java.util.HashSet;
import java.util.List;

/**
 * 사용자 입력값을 검증하는 클래스
 */
public class InputValidator {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    /**
     * 로또 구입 금액을 검증한다.
     *
     * @param input 사용자 입력 문자열
     * @return 검증된 구입 금액
     * @throws IllegalArgumentException 입력이 숫자가 아니거나 1,000원 단위가 아닌 경우
     */
    public int validatePurchaseAmount(String input) {
        int amount = parseInteger(input);
        validateAmountDivisible(amount);
        return amount;
    }

    /**
     * 당첨 번호를 검증한다.
     *
     * @param input 사용자 입력 문자열 (쉼표로 구분된 6개의 숫자)
     * @return 검증된 당첨 번호 리스트
     * @throws IllegalArgumentException 입력이 6개가 아니거나, 1-45 범위를 벗어나거나, 중복이 있는 경우
     */
    public List<Integer> validateWinningNumbers(String input) {
        List<Integer> numbers = parseNumbers(input);
        validateNumberCount(numbers);
        validateNumbersInRange(numbers);
        validateNoDuplicates(numbers);
        return numbers;
    }

    /**
     * 보너스 번호를 검증한다.
     *
     * @param input 사용자 입력 문자열
     * @param winningNumbers 당첨 번호 리스트
     * @return 검증된 보너스 번호
     * @throws IllegalArgumentException 입력이 1-45 범위를 벗어나거나 당첨 번호와 중복되는 경우
     */
    public int validateBonusNumber(String input, List<Integer> winningNumbers) {
        int bonusNumber = parseInteger(input);
        validateNumberInRange(bonusNumber);
        validateNotInWinningNumbers(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private List<Integer> parseNumbers(String input) {
        try {
            String[] tokens = input.split(",");
            return List.of(tokens).stream()
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private void validateAmountDivisible(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private void validateNumberCount(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateNumbersInRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateNumberInRange(number);
        }
    }

    private void validateNumberInRange(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateNoDuplicates(List<Integer> numbers) {
        if (numbers.size() != new HashSet<>(numbers).size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private void validateNotInWinningNumbers(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
