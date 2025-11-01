package lotto.view;

import static lotto.global.StringFormats.ERROR_INPUT_NULL_OR_BLANK;
import static lotto.global.StringFormats.ERROR_NOT_CONVERTIBLE_TO_INTEGER;
import static lotto.global.StringFormats.ERROR_PURCHASE_AMOUNT_NOT_DIVISIBLE;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public int readLottoPurchaseAmount() {
        while (true) {
            try {
                String input = Console.readLine();
                validateNotNullOrBlank(input);
                validateConvertibleToInteger(input);

                int lottoPurchaseAmount = Integer.parseInt(input);
                validateDivisibleBy1000(lottoPurchaseAmount);

                return lottoPurchaseAmount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Integer> readPrizeNumbers() {
        while (true) {
            try {
                String input = Console.readLine();
                validateNotNullOrBlank(input);

                return Arrays.stream(input.split(",")) // TODO: 예외처리 보충하기!
                        .map(Integer::valueOf)
                        .collect(Collectors.toList());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int readBonusNumber() {
        while (true) {
            try {
                String input = Console.readLine();
                validateNotNullOrBlank(input);
                validateConvertibleToInteger(input);

                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateNotNullOrBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ERROR_INPUT_NULL_OR_BLANK);
        }
    }

    private void validateConvertibleToInteger(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_CONVERTIBLE_TO_INTEGER);
        }
    }

    private void validateDivisibleBy1000(int input) {
        if (input % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_PURCHASE_AMOUNT_NOT_DIVISIBLE);
        }
    }
}
