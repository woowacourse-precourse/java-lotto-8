package lotto.io;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.dto.PurchaseAmountDto;
import lotto.domain.dto.WinningNumbersDto;

import java.util.ArrayList;
import java.util.List;

public class InputReader {

    public PurchaseAmountDto readPurchaseAmount() {
        String input = Console.readLine().replaceAll(" ", "");
        try {
            int amount = Integer.parseInt(input);
            validatePurchaseAmount(amount);

            return new PurchaseAmountDto(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    public WinningNumbersDto readWinningNumbers() {
        String input = Console.readLine().replaceAll(" ", "");
        String[] parts = input.split(",");
        if (parts.length != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개의 숫자여야 합니다.");
        }

        List<Integer> numbers = new ArrayList<>();
        try {
            for (String part : parts) {
                numbers.add(Integer.parseInt(part));
            }
            return new WinningNumbersDto(numbers);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private void validatePurchaseAmount(int amount) {
        if (amount < 1000 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.");
        }
    }

}
