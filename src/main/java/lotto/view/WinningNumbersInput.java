package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class WinningNumbersInput implements Input {

    private static final String LOTTO_INPUT = "[^[1-45](,[1-45]){5}$]";

    @Override
    public String readInput() {
        String input = Console.readLine();
        validate(input);
        return input;

    }

    public static void validate(String input) {

        boolean matches = Pattern.matches(LOTTO_INPUT, input);
        if (matches == false) {
            throw new IllegalArgumentException("당첨 번호를 다시 입력해주세요.");
        }
    }
}
