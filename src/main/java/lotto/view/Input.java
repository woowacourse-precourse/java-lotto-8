package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import lotto.common.ErrorMessage;

public class Input {
    public static int readPurchaseAmount() {
        try {
            return Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            String em = ErrorMessage.INVALID_PURCHASE_AMOUNT.getMessage();
            System.out.println(em);
            throw new NoSuchElementException(em);
        }
    }

    public static List<Integer> readWinningNumbers() {
        String[] input = Console.readLine().split(",");
        return parseWinningNumbers(input);

    }

    public static int readBonusNumber() {
        return Integer.parseInt(Console.readLine());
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
