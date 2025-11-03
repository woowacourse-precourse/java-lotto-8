package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Input {
    public static int readPurchaseAmount() {
        return Integer.parseInt(Console.readLine());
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
        return Arrays.stream(input)
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}
