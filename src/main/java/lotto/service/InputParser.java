package lotto.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.LottoValueConfig;
import lotto.exception.ErrorMessage;

public class InputParser {
    private static final String DELIMITER = ",";

    public int parsePurchaseAmount(String inputAmount) {
        int amount = parseToInt(inputAmount);
        validatePurchaseUnit(amount);
        validatePositive(amount);
        return amount;
    }

    public List<Integer> parseWinningNumbers(String inputNumbers) {
        if (inputNumbers.endsWith(DELIMITER) || inputNumbers.startsWith(DELIMITER)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }

        String[] tokens = inputNumbers.split(DELIMITER);

        try {
            return Arrays.stream(tokens)
                    .map(String::trim)
                    .map(this::parseToInt) // "a" 또는 "" (공백)이 여기서 걸림
                    .collect(Collectors.toList());
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    public int parseBonusNumber(String inputBonus) {
        return parseToInt(inputBonus.trim());
    }

    private int parseToInt(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    private void validatePurchaseUnit(int amount) {
        int unit = LottoValueConfig.LOTTO_PRICE.getValue();
        if (amount % unit != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage(unit));
        }
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_MINIMUM.getMessage(0));
        }
    }
}

