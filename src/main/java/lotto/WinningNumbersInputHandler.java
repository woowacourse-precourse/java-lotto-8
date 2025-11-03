package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class WinningNumbersInputHandler {
    private static final String INPUT_PROMPT = "당첨 번호를 입력해 주세요.";

    public Lotto readWinningNumbers() {
        System.out.println(INPUT_PROMPT);
        String input = Console.readLine();
        return parseAndValidate(input);
    }

    public Lotto parseAndValidate(String input) {
        List<Integer> numbers = parseNumbers(input);
        return new Lotto(numbers);
    }

    private List<Integer> parseNumbers(String input) {
        String[] parts = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            int number = parseNumber(part.trim());
            numbers.add(number);
        }
        return numbers;
    }

    private int parseNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
        }
    }
}

