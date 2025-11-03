package lotto.validator;

import java.util.ArrayList;
import java.util.List;

public class Validator {

    public void validatePurchasePrice(String input) {
        int purchasePrice = parseNumberForPurchase(input);
        validateBiggerThanZero(purchasePrice);
        validateThousandUnit(purchasePrice);
    }

    private int parseNumberForPurchase(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private void validateBiggerThanZero(int purchasePrice) {
        if (purchasePrice <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
    }

    private void validateThousandUnit(int purchasePrice) {
        if (purchasePrice % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public List<Integer> validateWinningNumber(String input) {
        List<String> numbers = List.of(input.split("[,]"));
        List<Integer> winningNumbers = new ArrayList<>();

        for (String number : numbers) {
            int eachNumber = parseNumberForWinning(number);
            winningNumbers.add(eachNumber);
        }
        return winningNumbers;
    }

    private int parseNumberForWinning(String number) {
        try {
            return Integer.parseInt(number.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    public int validateBonusNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }
}
