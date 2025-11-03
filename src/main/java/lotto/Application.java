package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("구입 금액을 입력해 주세요.");
        String purchaseAmountInput = Console.readLine();

        if (!purchaseAmountInput.matches("[0-9, ]+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
        String replacedPurchaseAmountInput = purchaseAmountInput
                .replaceAll("[, ]", "");

        int purchaseAmount = Integer.parseInt(replacedPurchaseAmountInput);
        if (purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }

        System.out.println(purchaseAmount);
    }
}
