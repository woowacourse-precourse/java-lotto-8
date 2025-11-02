package lotto.service;

import java.util.*;
import java.util.stream.Collectors;

public final class WinningInputParser {

    private static final int REQUIRED_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private WinningInputParser() {
    }

    public static List<Integer> parseWinning(final String input) {
        List<Integer> numbers = parseNumbers(input);
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicates(numbers);
        return numbers;
    }

    public static int parseBonus(final String input, final List<Integer> winning) {
        int bonus = parseSingleNumber(input);
        validateRange(List.of(bonus));
        validateBonusDuplicate(bonus, winning);
        return bonus;
    }

    private static List<Integer> parseNumbers(final String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private static int parseSingleNumber(final String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }

    private static void validateSize(final List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private static void validateRange(final List<Integer> numbers) {
        for (int n : numbers) {
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateDuplicates(final List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }
    }

    private static void validateBonusDuplicate(final int bonus, final List<Integer> winning) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
