package lotto.model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Validator {


    public int purchaseAmount(String purchaseAmount) {
        int digitPurchaseAmount = isDigit(purchaseAmount);
        isThousandUnit(digitPurchaseAmount);
        isNotZeroOrNegative(digitPurchaseAmount);

        return digitPurchaseAmount;
    }

    public List<Integer> winningNumber(String winningNumber) {
        String[] split = canSeparate(winningNumber);
        List<Integer> digit = isAllDigit(split);
        isNotDuplicate(digit);
        isOnlySixCount(digit);

        for (Integer number : digit) {
            isOverRange(number);
        }

        return digit;
    }

    private void isOnlySixCount(List<Integer> digit) {
        if (digit.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 개수는 6개 입력해야합니다.");
        }
    }


    public int bonusNumber(List<Integer> winningNumber, String inputBonusNumber) {
        int bonusNumber = isDigit(inputBonusNumber);
        isContainsNumber(winningNumber, bonusNumber);
        isOverRange(bonusNumber);

        return bonusNumber;
    }

    private void isContainsNumber(List<Integer> winningNumber, int bonusNumber) {
        if (winningNumber.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복 될 수 없습니다.");
        }
    }

    private void isOverRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 1 ~ 45 사이 숫자만 입력 가능합니다.");
        }
    }

    private void isNotDuplicate(List<Integer> digit) {
        Set<Integer> deduplication = new HashSet<>(digit);
        if (digit.size() != deduplication.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복된 값이 입력될 수 없습니다.");
        }
    }

    private List<Integer> isAllDigit(String[] split) {
        return Arrays.stream(split)
                .map(this::isDigit)
                .collect(Collectors.toList());
    }

    private String[] canSeparate(String winningNumber) {
        return winningNumber.split(",", -1);

    }

    private void isNotZeroOrNegative(int digitPurchaseAmount) {
        if (digitPurchaseAmount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 음수를 입력할 수 없습니다.");
        }
    }

    private int isDigit(String purchaseAmount) {
        try {
            return Integer.parseInt(purchaseAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 숫자만 입력할 수 있습니다.");
        }
    }

    private void isThousandUnit(int purchaseAmount) {
        if (purchaseAmount % 1_000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1,000원 단위로 나누어떨어져야합니다.");
        }
    }
}
