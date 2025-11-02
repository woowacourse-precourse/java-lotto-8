package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.LottoError;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public String readInput(String message) {
        System.out.println(message);
        return Console.readLine();
    }

    public int parseNumber(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(LottoError.INVALID_NUMBER.getMessage());
        }
        return Integer.parseInt(input.trim());
    }

    public List<Integer> parseNumbers(String input) {
        String[] tokens = input.split(",");

        return Arrays.stream(tokens)
                .map(String::trim)
                .map(this::parseNumber)
                .collect(Collectors.toList());
    }
}