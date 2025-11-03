package lotto.domain;

import java.util.Arrays;
import java.util.List;

import lotto.domain.LottoGameRules;

public class WinningNumbers {

    public WinningNumbers(String input) {
        String[] numbers = input.split(",");
        if (numbers.length != LottoGameRules.NUMBER_COUNT) {
            throw new IllegalArgumentException();
        }
    }
}
