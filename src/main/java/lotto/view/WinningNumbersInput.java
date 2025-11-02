package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;

import java.util.*;
import java.util.regex.Pattern;

public class WinningNumbersInput implements Input {

    private static final String LOTTO_INPUT = "^\\d+(,\\d+){5}$";

    @Override
    public Lotto readInput() {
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

    public Lotto split(String input) {
        List<Integer> numbers = Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .toList();

        return new Lotto(numbers);
    }

}
