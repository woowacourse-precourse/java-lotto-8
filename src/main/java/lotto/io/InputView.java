package lotto.io;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.exception.InvalidNumberFormatException;

public class InputView {

    private InputView() {
    }

    public static Integer getPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return getIntegerInput("구입 금액은 숫자여야 합니다.");
    }

    public static List<Integer> getWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String[] input = Console.readLine().split(",");
        return parseToIntegerList(input);
    }

    private static List<Integer> parseToIntegerList(String[] strings) {
        List<Integer> numbers;
        try {
            numbers = Arrays.stream(strings)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new InvalidNumberFormatException();
        }
        return numbers;
    }

    public static Integer getBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        return getIntegerInput("보너스 번호는 숫자여야 합니다.");
    }

    private static int getIntegerInput(String message) {
        try {
            String input = Console.readLine();
            return Integer.parseInt(input);
        } catch (Exception e) {
            String outputMessage = "[ERROR] " + message;
            System.out.println(outputMessage);
        }
        return 0;
    }

    public static void closeConsole() {
        Console.close();
    }
}
