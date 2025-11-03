package lotto;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class WinningNumbers {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(String input, String bonusInput) {
        this.numbers = parseNumbers(input);
        this.bonusNumber = parseBonus(bonusInput);
        validate();
    }

    private List<Integer> parseNumbers(String input) {
        try {
            return Stream.of(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 입력 형식이 잘못되었습니다.");
        }
    }

    private int parseBonus(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호 입력 형식이 잘못되었습니다.");
        }
    }

    private void validate() {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        if (new HashSet<>(numbers).size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        Stream.concat(numbers.stream(), Stream.of(bonusNumber))
                .filter(n -> n < 1 || n > 45)
                .findAny()
                .ifPresent(n -> { throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."); });
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
