package lotto.input;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.domain.WinningNumbers;
import lotto.util.IntegerParseUtils;
import lotto.util.NumbersInputValidator;

public class WinningNumbersReader implements InputReader<WinningNumbers> {

    private static final String NUMBER_DELIMITER = ",";

    @Override
    public WinningNumbers read() {

        printInputMessage();
        String input = readInput();
        String[] numbers = input.split(NUMBER_DELIMITER);

        NumbersInputValidator.validate(numbers);
        List<Integer> winningNumbers = parseNumbers(numbers);

        return WinningNumbers.from(winningNumbers);
    }

    private void printInputMessage() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    private String readInput() {
        return Console.readLine();
    }

    private List<Integer> parseNumbers(String[] numbers) {
        return Arrays.stream(numbers)
                .map(IntegerParseUtils::parseInt)
                .toList();
    }
}
