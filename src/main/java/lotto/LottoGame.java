package lotto;

import camp.nextstep.edu.missionutils.Console;

public class LottoGame {
    public void run() {
        System.out.println("구입 금액을 입력해주세요");
        int purchaseAmount = readPurchaseAmount();
        int numOfLottoes = caculatePurchaseNum(purchaseAmount);
    }

    public int caculatePurchaseNum(int purchaseAmount) {
        return purchaseAmount / 1000;
    }
    public int readPurchaseAmount() {
        while (true) {
            String rawPurchaseAmount = Console.readLine();
            try {
                validateNumeric(rawPurchaseAmount);
                int purchaseAmount = Integer.parseInt(rawPurchaseAmount);
                validatePurchaseAmount(purchaseAmount);
                return purchaseAmount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount % 1000 != 0 || purchaseAmount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.");
        }
    }

    public void validateNumeric(String rawNum) {
        try {
            Integer.parseInt(rawNum);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 입력입니다.");
        }
    }
}
