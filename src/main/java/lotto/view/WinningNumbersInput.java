package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;
import java.util.regex.Pattern;

public class WinningNumbersInput implements Input {

    private static final String LOTTO_INPUT = "^\\d+(,\\d+){5}$";

    @Override
    public List<Integer> readInput() {
        String input = Console.readLine();
        validateInputPattern(input);
        return split(input);
    }

    public void validateInputPattern(String input) {

        boolean matches = Pattern.matches(LOTTO_INPUT, input);
        if (!matches) {
            throw new IllegalArgumentException("당첨 번호를 다시 입력해주세요.");
        }
    }

    public List<Integer> split(String input) {
        List<Integer> numbers = Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .toList();

        validateNumberRange(numbers);
        validateDuplicate(numbers);

        return numbers;
    }

    public void validateNumberRange(List<Integer> numbers) {

        numbers.stream()
                .forEach(i -> {
                    if (i < 1 || i > 45) {
                        throw new IllegalArgumentException("1부터 45까지의 숫자만 입력 가능합니다.");
                    }
                });
    }

    public void validateDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);

        if (numbers.size() != unique.size()) {
            throw new IllegalArgumentException("중복된 숫자는 입력이 불가능합니다.");
        }

    }
}
