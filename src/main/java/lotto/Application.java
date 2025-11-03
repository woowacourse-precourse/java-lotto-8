package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        int purchaseAmount = readPurchaseAmount();
        System.out.println(purchaseAmount);
    }

    private static int readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입 금액을 입력해 주세요.");
                String purchaseAmountInput = Console.readLine();
                int amount = Validation.validateAmount(purchaseAmountInput);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
