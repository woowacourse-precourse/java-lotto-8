package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class InputView {
    private static final String PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_MESSAGE = "\n당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_MESSAGE = "\n보너스 번호를 입력해 주세요.";

    private final InputValidator validator;

    public InputView() {
        this.validator = new InputValidator();
    }

    public int readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_MESSAGE);
        return repeatUntilValid(() -> validator.validatePurchaseAmount(Console.readLine()));
    }

    public Lotto readWinningNumbers() {
        System.out.println(WINNING_NUMBERS_MESSAGE);
        return repeatUntilValid(() -> {
            List<Integer> numbers = validator.validateWinningNumbers(Console.readLine());
            return new Lotto(numbers);
        });
    }

    public int readBonusNumber() {
        System.out.println(BONUS_NUMBER_MESSAGE);
        return repeatUntilValid(() -> validator.validateBonusNumber(Console.readLine()));
    }

    private <T> T repeatUntilValid(InputSupplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FunctionalInterface
    private interface InputSupplier<T> {
        T get();
    }
}