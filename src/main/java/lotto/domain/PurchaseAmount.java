package lotto.domain;

import lotto.util.Configs;
import lotto.util.ExceptionMessages;

public class PurchaseAmount {
    private final int value;

    public PurchaseAmount(String input) {
        validateStringInput(input);
        long parsedNumber = parseToNumber(input.trim());
        validate(parsedNumber);
        this.value = (int) parsedNumber;
    }

    private void validateStringInput(String input) {
        checkNullInput(input);
        checkBlankInput(input);
        checkNumberFormat(input);
    }

    private void checkNullInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ExceptionMessages.NULL_INPUT.get());
        }
    }

    private void checkBlankInput(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessages.BLANK_INPUT.get());
        }
    }

    private void checkNumberFormat(String input) {
        try {
            Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessages.NON_NUMERIC_INPUT.get());
        }
    }

    private long parseToNumber(String input) {
        return Long.parseLong(input);
    }

    private void validate(long number) {
        checkAtLeastMin(number);
        checkAtMostMax(number);
        checkDivisibleByUnit(number);
    }

    private void checkDivisibleByUnit(long number) {
        if (number % Configs.PURCHASE_AMOUNT_UNIT.get() != 0) {
            throw new IllegalArgumentException(ExceptionMessages.WRONG_PURCHASE_UNIT_INPUT.get());
        }
    }

    private void checkAtLeastMin(long number) {
        if (number < Configs.MINIMUM_PURCHASE_AMOUNT.get()) {
            throw new IllegalArgumentException(ExceptionMessages.LESS_THAN_MINIMUM.get());
        }
    }

    private void checkAtMostMax(long number) {
        if (number > Configs.MAXIMUM_PURCHASE_AMOUNT.get()) {
            throw new IllegalArgumentException(ExceptionMessages.MORE_THAN_MAXIMUM.get());
        }
    }

    public int getValue() {
        return value;
    }
}
