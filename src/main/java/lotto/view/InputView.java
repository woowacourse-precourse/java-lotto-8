package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import lotto.util.Validator;

import java.util.function.Supplier;

public class InputView {

    // 구입금액 입력
    public String getPurchaseAmount() {
        return retryOnException(() -> {
            System.out.println("구입금액을 입력해 주세요.");
            String input = Console.readLine();
            Validator.validatePurchageAmount(input);
            return input;
        });
    }

    // 당첨 번호 입력
    public String getWinningNumbers() {
        return retryOnException(() -> {
            System.out.println("\n당첨 번호를 입력해 주세요.");
            String input = Console.readLine();
            Validator.validateWinningNumbers(input);
            return input;
        });
    }

    // 보너스 번호 입력
    public String getBonusNumber() {
        return retryOnException(() -> {
            System.out.println("\n보너스 번호를 입력해 주세요.");
            String input = Console.readLine();
            Validator.validateBonusNumber(input);
            return input;
        });
    }

    // 에러 발생 시 재입력
    private <T> T retryOnException(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
