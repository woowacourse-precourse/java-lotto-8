package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import lotto.common.ErrorMessage;

public class Input {
    public static int readPurchaseAmount() {
        while (true) {
            try {
                return Integer.parseInt(Console.readLine());
            } catch (NumberFormatException e) {
                System.out.println(ErrorMessage.INVALID_PURCHASE_AMOUNT.getMessage());
            }
        }
    }

    public static List<Integer> readWinningNumbers() {
        while (true) {
            try {
                String[] input = Console.readLine().split(",");
                return parseWinningNumbers(input);
            } catch (NumberFormatException e) {
                System.out.println(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
            }
        }
    }


    public static int readBonusNumber() {
        while (true) {
            try {
                return Integer.parseInt(Console.readLine());
            } catch (NumberFormatException e) {
                System.out.println(ErrorMessage.INVALID_BONUS_NUMBER_FORMAT.getMessage());
            }
        }
    }

    // TODO: 해당 로직이 컨트롤러에 있는게 맞을지 Input 클래스에 있는게 맞을지 생각해보기
    private static List<Integer> parseWinningNumbers(String[] input) {
        List<Integer> winningNumbers = new ArrayList<>();
        for (String number : input) {
            winningNumbers.add(Integer.parseInt(number.trim()));
        }
        return winningNumbers;
    }
}
