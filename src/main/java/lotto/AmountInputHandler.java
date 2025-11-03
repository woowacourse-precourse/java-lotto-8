package lotto;

import camp.nextstep.edu.missionutils.Console;

public class AmountInputHandler {
    private static final int LOTTO_PRICE = 1_000;
    private static final String INPUT_PROMPT = "구입금액을 입력해 주세요.";

    public int readAmount() {
        System.out.println(INPUT_PROMPT);
        String input = Console.readLine();
        return parseAndValidate(input);
    }

    private int parseAndValidate(String input) {
        int amount = parseAmount(input);
        validateAmount(amount);
        return amount;
    }

    public int parseAndValidateAmount(String input) {
        return parseAndValidate(input);
    }

    private int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 숫자여야 합니다.");
        }
    }

    private void validateAmount(int amount) {
        validatePositive(amount);
        validateDivisibleByThousand(amount);
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 0보다 커야 합니다.");
        }
    }

    private void validateDivisibleByThousand(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 1,000원 단위여야 합니다.");
        }
    }

    public int calculateLottoCount(int amount) {
        return amount / LOTTO_PRICE;
    }
}

