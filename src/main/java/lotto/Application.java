package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;


public class Application {
    public static void main(String[] args) {
        PurchaseAmount amount = readPurchaseAmount();      // 구입금액 입력/검증
    }

    private static PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String line = Console.readLine();
                int amount = readValidatedAmount(line);
                return new PurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readValidatedAmount(String input) {
        String trimmed = input.trim();
        if (trimmed.isEmpty()) throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
        if (trimmed.contains(".")) throw new IllegalArgumentException("[ERROR] 정수만 입력할 수 있습니다.");
        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
        }
    }
}