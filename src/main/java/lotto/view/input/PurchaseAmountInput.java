package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;

public class PurchaseAmountInput implements Input {

    @Override
    public Integer readInput() {
        int amount = Integer.parseInt(Console.readLine());
        validate(amount);
        return amount;
    }

    private void validate(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("1000원 단위로 구매가능합니다.");
        }
    }
}