package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.InputParser;

import java.util.List;

public class InputView {

    public int readPurchaseAmount() {
        String input = Console.readLine();
        return InputParser.parseAmount(input);
    }

    public List<Integer> readWinningNumbers() {
        String input = Console.readLine();
        return InputParser.parseNumbers(input);
    }

    public int readBonusNumber() {
        String input = Console.readLine();
        return InputParser.parseAmount(input);
    }
}
