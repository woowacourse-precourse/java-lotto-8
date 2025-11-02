package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            String input = Console.readLine();
            try {
                validateNumeric(input);
                int purchaseAmount = Integer.parseInt(input);
                validateAmountUnit(purchaseAmount);
                return purchaseAmount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 1. 숫자인지 검증
    private void validateNumeric(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    // 2. 1,000원 단위인지 검증
    private void validateAmountUnit(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    // TODO: 3단계에서 당첨 번호 입력 메서드 추가
}