package lotto.validator;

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
}
