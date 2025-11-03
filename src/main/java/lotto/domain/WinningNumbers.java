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
        validateNumberRange(this.numbers);
        validateNoDuplicateNumbers(this.numbers);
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

    private void validateNumberRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> number < LottoGameRules.MIN_NUMBER || number > LottoGameRules.MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateNoDuplicateNumbers(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }
}