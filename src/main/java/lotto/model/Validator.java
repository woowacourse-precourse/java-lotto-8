package lotto.model;

public class Validator {


    public void purchaseAmount(String purchaseAmount) {
        try {
            int digitPurchaseAmount = isDigit(purchaseAmount);
            isThousandUnit(digitPurchaseAmount);
            isNotZeroOrNegative(digitPurchaseAmount);
        } catch (IllegalArgumentException e) {

        }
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
