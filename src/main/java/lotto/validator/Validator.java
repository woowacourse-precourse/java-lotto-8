package lotto.validator;

import java.util.HashSet;
import java.util.List;

public class Validator {

    private static final int PRICE = 1000;

    // 입력한 구매금액이 양수 숫자여야 한다.
    public static int validatePurchaseBill(String lottoPurchase) {
        int amount;
        try {
            amount = Integer.parseInt(lottoPurchase);
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 양수여야 합니다.");
        }
        return amount;
    }

    // 구입 금액은 1000원 단위여야 한다.
    public static void validateTicketBill(int bill) {
        if (bill % PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public static void validateWinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.size() != 6)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        if (winningNumbers.stream().anyMatch(n -> n <= 0 || n > 45))
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이의 양수여야 합니다.");
        if (new HashSet<>(winningNumbers).size() != winningNumbers.size())
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복이 있습니다.");
        if (bonusNumber <= 0 || bonusNumber > 45)
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이의 양수여야 합니다.");
        if (winningNumbers.contains(bonusNumber))
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
}
