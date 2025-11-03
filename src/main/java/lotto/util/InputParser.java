package lotto.util;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int WINNING_NUMBER_COUNT = 6;

    public static int parsePurchaseAmount(String input) {
        validateIsNumber(input, "[ERROR] 구입 금액은 숫자여야 합니다.");
        int amount = Integer.parseInt(input);
        validatePurchaseAmount(amount);
        return amount;
    }

    private static void validateIsNumber(String input, String errorMessage) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static void validatePurchaseAmount(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원으로 나누어 떨어져야 합니다.");
        }
    }

    public static List<Integer> parseWinningNumbers(String input) {
        String[] numberStrings = input.split(",");
        validateWinningNumberCount(numberStrings);
        List<Integer> numbers = new ArrayList<>();
        for (String numberStr : numberStrings) {
            String stripedStr = numberStr.strip();
            validateIsNumber(stripedStr, "[ERROR] 당첨 번호는 숫자로만 입력해야 합니다.");
            int number = Integer.parseInt(stripedStr);
            validateLottoNumberRange(number);
            numbers.add(number);
        }
        validateNoDuplicates(numbers);
        return numbers;
    }

    private static void validateWinningNumberCount(String[] numbers) {
        if (numbers.length != WINNING_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private static void validateNoDuplicates(List<Integer> numbers) {
        long distinctCount = numbers.stream().distinct().count();
        if (distinctCount != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }
    }

    public static int parseBonusNumber(String input, List<Integer> winningNumbers) {
        validateIsNumber(input, "[ERROR] 보너스 번호는 숫자여야 합니다.");
        int bonusNumber = Integer.parseInt(input);
        validateLottoNumberRange(bonusNumber);
        validateBonusNumber(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    private static void validateLottoNumberRange(int number) {
        if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호와 보너스 번호는 중복될 수 없습니다.");
        }
    }
}
