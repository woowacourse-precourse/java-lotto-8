package lotto.validator;

import lotto.enums.LottoGameConstants;
import lotto.enums.ErrorMessage;
import lotto.exception.LottoGameException;

public class WalletValidator extends Validator<String> {
    private static final WalletValidator INSTANCE = new WalletValidator();
    private static final long MIN_AMOUNT = 0;
    public static final String STRING = "\\d+";

    private WalletValidator() {
    }

    public static WalletValidator getInstance() {
        return INSTANCE;
    }

    @Override
    protected ErrorMessage getNullErrorMessage() {
        return ErrorMessage.WALLET_IS_NULL;
    }

    @Override
    protected void performValidation(final String amount) {
        validateNotEmpty(amount);
        validateNotBlank(amount);
        validateOnlyNumbers(amount);
        Long parsedAmount = parseLong(amount);
        validatePositive(parsedAmount);
        validateDivisibleByPriceUnit(parsedAmount);
    }

    private void validateNotEmpty(final String amount) {
        if (amount.isEmpty()) {
            throw new LottoGameException(ErrorMessage.INPUT_EMPTY);
        }
    }

    private void validateNotBlank(final String amount) {
        if (amount.isBlank()) {
            throw new LottoGameException(ErrorMessage.INPUT_BLANK);
        }
    }

    private void validateOnlyNumbers(final String amount) {
        if (!amount.matches(STRING)) {
            throw new LottoGameException(ErrorMessage.INPUT_ONLY_NUMBERS);
        }
    }

    private Long parseLong(final String amount) {
        try {
            return Long.parseLong(amount);
        } catch (NumberFormatException e) {
            throw new LottoGameException(ErrorMessage.INPUT_ONLY_NUMBERS);
        }
    }

    private void validatePositive(final Long amount) {
        if (amount <= MIN_AMOUNT) {
            throw new LottoGameException(ErrorMessage.WALLET_NOT_POSITIVE);
        }
    }

    private void validateDivisibleByPriceUnit(final Long amount) {
        if (amount % LottoGameConstants.TICKET_PRICE != 0) {
            throw new LottoGameException(ErrorMessage.WALLET_NOT_DIVISIBLE_BY_THOUSAND);
        }
    }
}
