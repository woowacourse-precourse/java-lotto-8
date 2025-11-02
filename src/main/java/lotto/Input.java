package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Input {
    private static final int PRICE = 1000;

    private Input() {
    }

    public static int readAmount() {
        String line = Console.readLine();
        validateDigits(line);
        int amount = Integer.parseInt(line);
        validatePositive(amount);
        validateDivisible(amount);
        return amount;
    }

    public static List<Integer> readWinningNumbers() {
        String line = Console.readLine();
        List<Integer> numbers = parseNumbers(line);
        validateLottoNumbers(numbers);
        return numbers;
    }

    public static int readBonusNumber() {
        String line = Console.readLine();
        validateDigits(line);
        int bonus = Integer.parseInt(line);
        validateLottoNumber(bonus);
        return bonus;
    }

    private static void validateDigits(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }
        for (char c : line.toCharArray()) {
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("숫자만 입력 가능합니다.");
            }
        }
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("구입 금액은 양수여야 합니다.");
        }
    }

    private static void validateDivisible(int amount) {
        if (amount % PRICE != 0) {
            throw new IllegalArgumentException("구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private static List<Integer> parseNumbers(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }

        String[] tokens = line.split(",");
        List<Integer> numbers = Arrays.stream(tokens)
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        return numbers;
    }

    private static void validateLottoNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }

        for (int num : numbers) {
            validateLottoNumber(num);
        }

        long distinct = numbers.stream().distinct().count();
        if (distinct != 6) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }
    }

    private static void validateLottoNumber(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}