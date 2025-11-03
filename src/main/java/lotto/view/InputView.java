package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.validator.InputValidator;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return readWithRetry(() -> {
            String input = Console.readLine();
            return InputValidator.validatePurchaseAmount(input);
        });
    }

    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return readWithRetry(() -> {
            String input = Console.readLine();
            return InputValidator.validateWinningNumbers(input);
        });
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return readWithRetry(() -> {
            String input = Console.readLine();
            return InputValidator.validateBonusNumber(input);
        });
    }

    private <T> T readWithRetry(InputSupplier<T> supplier) {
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