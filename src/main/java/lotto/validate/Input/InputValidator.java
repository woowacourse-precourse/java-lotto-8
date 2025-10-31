package lotto.validate.Input;

import java.util.regex.Pattern;

import static lotto.domain.amount.BuyAmountErrorMessage.INVALID_LOTTO_BUY_AMOUNT;
import static lotto.domain.lotto.LottoErrorMessage.INVALID_LOTTO_NUMBER_RANGE;
import static lotto.validate.Input.InputErrorMessage.*;

public class InputValidator {

    private static final Pattern INPUT_NUMBER_FORMAT = Pattern.compile("^[0-9]*$");
    private static final Pattern INPUT_WINNER_NUMBER_FORMAT = Pattern.compile("^([0-9]+,)+([0-9]+)");

    private static final Pattern BONUS_NUMBER_FORMAT = Pattern.compile("([1-9][0-9]{2})");
    private static final Pattern WINNER_NUMBER_FORMAT = Pattern.compile("([1-9][0-9]{3})");
    private static final Pattern BUY_AMOUNT_NUMBER_FORMAT = Pattern.compile("([1-9][0-9]{7})");

    public void buyAmountValidate(String input) {
        validateBlank(input);
        validateOnlyNumber(input);
        validateBuyAmountNumberFormat(input);
    }

    public void winnerNumberValidate(String input) {
        validateBlank(input);
        validateWinnerNumberFormat(input);
        validateNumberOver(input);
    }

    public void bonusNumberValidate(String input) {
        validateBlank(input);
        validateOnlyNumber(input);
        validateBonusNumberNumberFormat(input);
    }

    private void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(BLANK_INPUT.getMessage());
        }
    }

    private void validateOnlyNumber(String input) {
        if (!INPUT_NUMBER_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException(INVALID_NUMBER_INPUT_FORMAT.getMessage());
        }
    }

    private void validateBuyAmountNumberFormat(String input) {
        if (BUY_AMOUNT_NUMBER_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException(INVALID_LOTTO_BUY_AMOUNT.getMessage());
        }
    }

    private void validateBonusNumberNumberFormat(String input) {
        if (BONUS_NUMBER_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    private void validateWinnerNumberFormat(String input) {
        if (!INPUT_WINNER_NUMBER_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException(INVALID_MATCH_NUMBER_FORMAT.getMessage());
        }
    }

    private void validateNumberOver(String input) {
        if (WINNER_NUMBER_FORMAT.matcher(input).find()) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }
}
