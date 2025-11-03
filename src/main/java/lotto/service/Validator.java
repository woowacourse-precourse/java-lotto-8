package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.constants.ErrorMessage;
import lotto.constants.LottoConfig;
import lotto.domain.Lotto;

public class Validator {

    public static int validatePurchaseAmount(String input) {
        int amount = validateIsNumber(input);
        int price = LottoConfig.LOTTO_PRICE.getValue();

        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_AMOUNT_NEGATIVE.getMessage());
        }

        if (amount % price != 0) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_AMOUNT_INVALID_UNIT.format(price));
        }
        return amount;
    }

    public static List<Integer> validateWinningNumbers(String input) {
        String[] parts = input.split(",");
        int lottoSize = LottoConfig.LOTTO_SIZE.getValue();

        if (parts.length != lottoSize) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBER_INVALID_FORMAT.format(lottoSize));
        }

        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            numbers.add(validateIsNumber(part.trim()));
        }
        return numbers;
    }


    public static int validateBonusNumber(String input, Lotto winningNumbers) {
        int bonusNumber = validateIsNumber(input);

        Lotto.validateNumberRange(bonusNumber);

        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_DUPLICATED.getMessage());
        }

        return bonusNumber;
    }


    private static int validateIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMBER.getMessage());
        }
    }
}
