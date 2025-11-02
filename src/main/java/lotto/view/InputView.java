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

    public static List<Integer> getWinningNumbers() {
        OutputView.printWinningNumberRequest();
        try {
            String winningNumberInput = readLine();
            return List.of(winningNumberInput.trim().split(","))
                    .stream()
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("당첨 번호는 1~45 사이의 자연수 6개여야 합니다.");
        }
    }

    public static int getBonusNumber() {
        OutputView.printBonusNumberRequest();
        try {
            String bonusNumberInput = Console.readLine();
            return Integer.parseInt(bonusNumberInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("보너스 번호는 1~45 사이의 자연수여야 합니다.");
        }
    }
}
