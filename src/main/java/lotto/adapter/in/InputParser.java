package lotto.adapter.in;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputParser {

    public static Integer parsePayAmount(String amount) {
        return Integer.valueOf(amount);
    }

    public static List<Integer> parseWinningNumbers(String winning_lotto) {
        return Arrays.stream(winning_lotto.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static Integer parseBonusNumber(String bonus_number) {
        return Integer.valueOf(bonus_number);
    }
}
