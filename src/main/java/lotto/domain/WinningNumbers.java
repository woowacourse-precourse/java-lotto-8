package lotto.domain;

import java.util.Arrays;
import java.util.List;

public class WinningNumbers {

    public WinningNumbers(String input) {
        String[] numbers = input.split(",");
        if (numbers.length != 6) {
            throw new IllegalArgumentException();
        }
    }
}
