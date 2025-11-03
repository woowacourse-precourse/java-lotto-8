package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.util.IntParser;

public class InputView {

    public int readLottoPurchaseAmount() {
        String input = Console.readLine();
        return IntParser.parse(input);
    }

    public List<Integer> readWinningNumbers() {
        String input = Console.readLine();
        return Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .toList();
    }

    public int readBonusNumber() {
        String input = Console.readLine();
        return IntParser.parse(input);
    }
}
