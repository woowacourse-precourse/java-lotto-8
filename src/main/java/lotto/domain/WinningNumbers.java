package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class WinningNumbers {

    private final List<Integer> numbers;

    public WinningNumbers(String input) {
        String[] stringNumbers = input.split(",");
        if (stringNumbers.length != LottoGameRules.NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        this.numbers = parseNumbers(stringNumbers);
    }

    private List<Integer> parseNumbers(String[] stringNumbers) {
        List<Integer> parsedNumbers = new ArrayList<>();
        try {
            for (String s : stringNumbers) {
                parsedNumbers.add(Integer.parseInt(s.trim()));
            }
            return parsedNumbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }
}