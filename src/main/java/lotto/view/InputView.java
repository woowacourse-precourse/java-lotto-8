package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import lotto.support.ErrorMessage;

public final class InputView {
    public int readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        if (line == null) throw new IllegalArgumentException(ErrorMessage.PREFIX + "입력이 비어 있습니다.");
        int money = parseInt(line.trim());
        validateMoney(money);
        return money;
    }

    public List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        if (line == null) throw new IllegalArgumentException(ErrorMessage.PREFIX + "입력이 비어 있습니다.");
        List<Integer> numbers = parseNumbers(line);
        validateWinningNumbers(numbers);
        return numbers;
    }

    public int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println("보너스 번호를 입력해 주세요.");
        String line = Console.readLine();
        if (line == null) throw new IllegalArgumentException(ErrorMessage.PREFIX + "입력이 비어 있습니다.");
        int bonus = parseInt(line.trim());
        validateBonus(bonus, winningNumbers);
        return bonus;
    }

    private int parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "숫자만 입력해야 합니다.");
        }
    }

    private List<Integer> parseNumbers(String input) {
        String[] parts = input.split(",");
        return Arrays.stream(parts)
                .map(String::trim)
                .map(this::parseInt)
                .toList();
    }

    private void validateMoney(int money) {
        if (money <= 0) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "구입 금액은 0보다 커야 합니다.");
        }
        if (money % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private void validateWinningNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "당첨 번호는 6개여야 합니다.");
        }
        boolean outOfRange = numbers.stream().anyMatch(n -> n < 1 || n > 45);
        if (outOfRange) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        Set<Integer> unique = new TreeSet<>(numbers);
        if (unique.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "당첨 번호는 중복될 수 없습니다.");
        }
    }

    private void validateBonus(int bonus, List<Integer> winningNumbers) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}


