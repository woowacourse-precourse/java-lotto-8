package lotto.domain;

import lotto.Lotto;
import lotto.constants.LottoConstants;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumbers {
    private static final String DELIMITER = ",";
    private final Lotto lotto;

    public WinningNumbers(List<Integer> numbers) {
        validateNumbers(numbers);
        this.lotto = new Lotto(numbers);
    }

    public WinningNumbers(String input) {
        List<Integer> numbers = parse(input);
        validateNumbers(numbers);
        this.lotto = new Lotto(numbers);
    }

    private static List<Integer> parse(String input) {
        String[] numberStrings = input.split(DELIMITER);
        return Arrays.stream(numberStrings)
                .map(String::trim)
                .map(WinningNumbers::parseToInteger)
                .collect(Collectors.toList());
    }

    private static Integer parseToInteger(String numberString) {
        try {
            return Integer.parseInt(numberString.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private void validateNumbers(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        long distinctCount = numbers.stream()
                .distinct()
                .count();
        if (distinctCount != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    public boolean containsNumber(int number) {
        return lotto.contains(number);
    }

    public int countMatchWith(lotto.Lotto otherLotto) {
        return lotto.countMatch(otherLotto);
    }

    public Lotto getLotto() {
        return lotto;
    }
}

