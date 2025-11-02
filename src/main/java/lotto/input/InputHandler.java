package lotto.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.exception.ErrorMessage;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InputHandler {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "당첨 번호를 입력해 주세요.";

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
        validateIsNotNull(input, ErrorMessage.MONEY_NOT_NUMBER);
        validateIsNotEmpty(input, ErrorMessage.MONEY_NOT_NUMBER);
        return parseInteger(input);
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

    private Integer parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_NUMBER.message());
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
        if (input.contains(", ")) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_NOT_NUMBER.message());
        }
    }

    private List<Integer> parseIntegerList(String input) {
        try {
            return Stream.of(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_NOT_NUMBER.message());
        }
    }
}

