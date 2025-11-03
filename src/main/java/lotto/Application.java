package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("구입금액을 입력해 주세요.");
        String amountStr = Console.readLine();

        int amount = validatePurchaseAmount(amountStr);
    }

    public static int validatePurchaseAmount(String input) {
        if (input == null) {
        throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        int amount;
        try {
            amount = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }

        if (amount <= 1000) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        return amount;

    }}
