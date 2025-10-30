package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public int readLottoPrice() {
        String input = Console.readLine();
        validateNotNullOrBlank(input);
        validateConvertibleToInteger(input);

        int lottoPrice = Integer.parseInt(input);
        validateDivisibleBy1000(lottoPrice);

        return lottoPrice;
    }

    public void validateNotNullOrBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 값이 입력되지 않았습니다.");
        }
    }

    public void validateConvertibleToInteger(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    public void validateDivisibleBy1000(int input) {
        if (input % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위로 입력해야 합니다.");
        }
    }
}
