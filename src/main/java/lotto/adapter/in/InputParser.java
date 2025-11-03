package lotto.adapter.in;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputParser {

    public static Integer parsePayAmount(String amount) {
        return Integer.valueOf(amount);
    }

    public static List<Integer> parseWinningLottoNumbers(String winningLottoNumbers) {
        return Arrays.stream(winningLottoNumbers.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static Integer parseBonusNumber(String bonusNumber) {
        return Integer.valueOf(bonusNumber);
    }
}
