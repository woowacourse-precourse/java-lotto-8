package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.*;
import java.util.regex.Pattern;

public class WinningNumbersInput implements Input {

    private static final String LOTTO_INPUT = "^\\d+(,\\d+){5}$";

    @Override
    public List<Integer>  readInput() {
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
        return Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .peek(this::validateNumberRange)
                .toList();
    }

    public void validateNumberRange(int number) {

        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("당첨 번호는 1부터 45까지만 입력가능합니다");
        }
    }
}
