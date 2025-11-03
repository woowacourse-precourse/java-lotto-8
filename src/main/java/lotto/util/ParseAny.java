package lotto.util;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.constant.Errors;
import lotto.validator.LottoValidator;

public class ParseAny {
    public static List<Integer> parseWinningNumbers(String winningNumbers) {
        LottoValidator.ifWinningNumbersNull(winningNumbers);

        List<Integer> verifiedWinningNumbers = new ArrayList<>();
        for (String winningNumber : winningNumbers.split(",")) {
            verifiedWinningNumbers.add(parseInt(winningNumber.trim()));
        }

        return verifiedWinningNumbers;
    }

    public static int parseBonusNumber(String bonusNumber) {
        String[] numbers = LottoValidator.ifBonusNumberSingle(bonusNumber);

        return parseInt(numbers[0]);
    }

    public static int parseInt(String numbers) {
        try {
            return Integer.parseInt(numbers);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Errors.REQUIRE_NUMBER);
        }
    }
}
