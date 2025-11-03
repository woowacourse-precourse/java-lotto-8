package lotto.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.BonusNumber;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.exception.ErrorMessage;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InputHandler {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "보너스 번호를 입력해 주세요.";
    private static final String COMMA_SEPARATOR = ",";
    private static final String COMMA_WITH_SPACE = ", ";

    public PurchaseAmount readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
        return requestPurchaseAmount();
    }

    private PurchaseAmount requestPurchaseAmount() {
        try {
            return PurchaseAmount.from(parseToInteger(Console.readLine()));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            return requestPurchaseAmount();
        }
    }

    Integer parseToInteger(String input) {
        return parseToInteger(input, ErrorMessage.MONEY_NOT_NUMBER);
    }

    Integer parseToInteger(String input, ErrorMessage errorMessage) {
        validateIsNotNull(input, errorMessage);
        validateIsNotEmpty(input, errorMessage);
        return parseInteger(input, errorMessage);
    }

    private void validateIsNotNull(String input, ErrorMessage errorMessage) {
        if (input == null) {
            throw new IllegalArgumentException(errorMessage.message());
        }
    }

    private void validateIsNotEmpty(String input, ErrorMessage errorMessage) {
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage.message());
        }
    }

    private Integer parseInteger(String input, ErrorMessage errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(errorMessage.message());
        }
    }

    public WinningNumbers readWinningNumbers() {
        System.out.println(WINNING_NUMBERS_PROMPT);
        return requestWinningNumbers();
    }

    private WinningNumbers requestWinningNumbers() {
        try {
            return WinningNumbers.from(parseToIntegerList(Console.readLine()));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            return requestWinningNumbers();
        }
    }

    List<Integer> parseToIntegerList(String input) {
        validateIsNotNull(input, ErrorMessage.WINNING_NUMBERS_NOT_NUMBER);
        validateIsNotEmpty(input, ErrorMessage.WINNING_NUMBERS_NOT_NUMBER);
        validateNoSpaceAfterComma(input);
        return parseIntegerList(input);
    }

    private void validateNoSpaceAfterComma(String input) {
        if (input.contains(COMMA_WITH_SPACE)) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_NOT_NUMBER.message());
        }
    }

    private List<Integer> parseIntegerList(String input) {
        try {
            return Stream.of(input.split(COMMA_SEPARATOR))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_NOT_NUMBER.message());
        }
    }

    public BonusNumber readBonusNumber(WinningNumbers winningNumbers) {
        System.out.println(BONUS_NUMBER_PROMPT);
        return requestBonusNumber(winningNumbers);
    }

    private BonusNumber requestBonusNumber(WinningNumbers winningNumbers) {
        try {
            String input = Console.readLine();
            validateIsSingleNumber(input);
            return BonusNumber.from(parseToInteger(input, ErrorMessage.BONUS_NUMBER_NOT_NUMBER), winningNumbers);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            return requestBonusNumber(winningNumbers);
        }
    }

    void validateIsSingleNumber(String input) {
        if (input != null && input.contains(COMMA_SEPARATOR)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_NOT_SINGLE.message());
        }
    }
}

