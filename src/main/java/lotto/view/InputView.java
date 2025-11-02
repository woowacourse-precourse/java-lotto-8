package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.ExceptionMessage;

import java.util.Arrays;
import java.util.List;

public class InputView {
    public int readPurchaseAmount() {
        try {
            return Integer.parseInt(Console.readLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_PURCHASE_AMOUNT_FORMAT);
        }
    }

    public List<Integer> readWinningNumbers() {
        try {
            return Arrays.stream(Console.readLine()
                    .split(",", -1)) // -1: 마지막 쉼표 이후 빈 문자열까지 포함하여 반환
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_WINNING_NUMBER_FORMAT);
        }
    }

    public int readBonusNumber() {
        try {
            return Integer.parseInt(Console.readLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_BONUS_NUMBER_FORMAT);
        }
    }
}
