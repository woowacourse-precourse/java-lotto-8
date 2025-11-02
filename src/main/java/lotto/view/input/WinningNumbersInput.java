package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;

import java.util.*;
import java.util.regex.Pattern;

public class WinningNumbersInput implements Input {

    private static final String LOTTO_INPUT = "^\\d+(,\\d+){5}$";
    private static final String SPLIT_REGEX = ",";

    @Override
    public Lotto readInput() {
        String input = Console.readLine();
        validateInputPattern(input);
        Lotto lotto = makeLotto(split(input));
        return lotto;
    }

    public void validateInputPattern(String input) {

        boolean matches = Pattern.matches(LOTTO_INPUT, input);
        if (!matches) {
            throw new IllegalArgumentException("당첨 번호를 다시 입력해주세요.");
        }
    }

    public List<Integer> split(String input) {
        return Arrays.stream(input.split(SPLIT_REGEX))
                .map(Integer::parseInt)
                .toList();

    }

    public Lotto makeLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

}
