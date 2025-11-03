package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputValidator {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_PURCHASE_AMOUNT = 1000;

    public static int validatePurchaseAmount(String input) {
        int amount = parseToInt(input);
        validateAmountRange(amount);
        validateAmountUnit(amount);
        return amount;
    }

    private static int parseToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
    }

    private static void validateAmountRange(int amount) {
        if (amount < MIN_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 최소 1,000원 이상이어야 합니다.");
        }
    }

    private static void validateAmountUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해 주세요.");
        }
    }

    public static int getLottoCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    public static Lotto parseWinningNumbers(String input) {
        List<Integer> numbers = parseNumbers(input);
        return new Lotto(numbers);
    }

    private static List<Integer> parseNumbers(String input) {
        String[] numberStrings = input.split(",");
        List<Integer> numbers = Arrays.stream(numberStrings)
                .map(String::trim)
                .map(InputValidator::parseToInt)
                .collect(Collectors.toList());
        return numbers;
    }

    public static int validateBonusNumber(String input, Lotto winningLotto) {
        int bonusNumber = parseToInt(input);
        validateBonusNumberRange(bonusNumber);
        validateBonusNumberDuplicate(bonusNumber, winningLotto);
        return bonusNumber;
    }

    private static void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < Lotto.MIN_NUMBER || bonusNumber > Lotto.MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateBonusNumberDuplicate(int bonusNumber, Lotto winningLotto) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}

