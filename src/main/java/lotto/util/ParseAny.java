package lotto.util;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.constant.Errors;

public class ParseAny {
    public static List<Integer> parseList(String winningNumbers) {

        List<Integer> verifiedWinningNumbers = new ArrayList<>();
        for (String winningNumber : winningNumbers.split(",")) {
            verifiedWinningNumbers.add(parseInt(winningNumber.trim()));
        }

        return verifiedWinningNumbers;
    }

    public static int parseInt(String winningNumbers) {
        try {
            return Integer.parseInt(winningNumbers);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Errors.REQUIRE_NUMBER);
        }
    }
}
