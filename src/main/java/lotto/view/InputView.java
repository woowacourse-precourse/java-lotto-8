package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.global.error.ErrorMessage;

public class InputView {

    public PurchaseAmount readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return new PurchaseAmount(input);
    }

    public Lotto readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        List<Integer> numbers = parseNumbers(input);
        return new Lotto(numbers);
    }

    public int readBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        validateBonusNumber(input);
        return Integer.parseInt(input);
    }

    private List<Integer> parseNumbers(String input) {
        String[] parts = input.split(",");
        if (parts.length != 6) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_INVALID_FORMAT.getMessage());
        }
        try {
            return Arrays.stream(parts)
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_NOT_A_NUMBER.getMessage());
        }
    }

    private void validateBonusNumber(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_NOT_A_NUMBER.getMessage());
        }
    }
}