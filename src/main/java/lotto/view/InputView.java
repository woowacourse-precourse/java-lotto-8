package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {
    public static int getLottoBuyPrice() {
        OutputView.printBuyAmountRequest();
        try {
            String buyPriceInput = readLine();
            return Integer.parseInt(buyPriceInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000 단위의 숫자여야 합니다.");
        }
    }

}
