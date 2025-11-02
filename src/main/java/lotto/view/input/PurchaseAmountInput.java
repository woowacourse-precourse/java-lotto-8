package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class PurchaseAmountInput implements Input {

    private static final int UNIT_AMOUNT = 1000;
    private static final String AMOUNT_PATTERN = "^\\d+$";

    @Override
    public Integer readInput() {
        String input = Console.readLine();
        validatePattern(input);
        int amount = Integer.parseInt(Console.readLine());
        validate(amount);
        return amount;
    }

    private void validate(int amount) {
        if (amount % UNIT_AMOUNT != 0) {
            throw new IllegalArgumentException("1000원 단위로 구매가능합니다.");
        }
    }

    private void validatePattern(String amount) {

        if (!Pattern.matches(AMOUNT_PATTERN, amount)) {
            throw new IllegalArgumentException("입력이 올바르지 않습니다.");
        }
    }
}