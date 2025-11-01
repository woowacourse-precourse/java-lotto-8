package lotto.domain;

import lotto.util.Configs;
import lotto.util.ExceptionMessages;
import lotto.util.InputValidator;

public class LottoNumber {

    private final int number;

    public LottoNumber(String input) {
        validateStringInput(input);
        int parsedNumber = parseToNumber(input.trim());
        validate(parsedNumber);
        this.number = parsedNumber;
    }

    private void validateStringInput(String input) {
        InputValidator.validateNumeric(input);
    }

    private int parseToNumber(String input) {
        return Integer.parseInt(input);
    }

    private void validate(int number) {
        checkAtLeastMin(number);
        checkAtMostMax(number);
    }

    private void checkAtLeastMin(long number) {
        if (number < Configs.MIN_LOTTO_NUMBER.get()) {
            throw new IllegalArgumentException(ExceptionMessages.LESS_THAN_MINIMUM_LOTTO_NUMBER.get());
        }
    }

    private void checkAtMostMax(long number) {
        if (number > Configs.MAX_LOTTO_NUMBER.get()) {
            throw new IllegalArgumentException(ExceptionMessages.MORE_THAN_MAXIMUM_LOTTO_NUMBER.get());
        }
    }

    public int getNumber() {
        return number;
    }
}
