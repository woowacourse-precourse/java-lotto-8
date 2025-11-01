package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public int readLottoPurchaseAmount() {
        String input = Console.readLine();
        validateNotNullOrBlank(input);
        validateConvertibleToInteger(input);

        int lottoPurchaseAmount = Integer.parseInt(input);
        validateDivisibleBy1000(lottoPurchaseAmount);

        return lottoPurchaseAmount;
    }

    public List<Integer> readPrizeNumbers() {
        String input = Console.readLine();
        validateNotNullOrBlank(input);

        return Arrays.stream(input.split(",")) // TODO: 예외처리 보충하기!
                .map(Integer::valueOf)
                .collect(Collectors.toList());
    }

    public int readBonusNumber() {
        String input = Console.readLine();
        validateNotNullOrBlank(input);
        validateConvertibleToInteger(input);

        return Integer.parseInt(input);
    }

    private void validateNotNullOrBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 값이 입력되지 않았습니다.");
        }
    }

    private void validateConvertibleToInteger(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private void validateDivisibleBy1000(int input) {
        if (input % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위로 입력해야 합니다.");
        }
    }
}
