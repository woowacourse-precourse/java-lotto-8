package lotto;

import java.util.List;

public class LottoValidator {

    public static void validateAmount(String input) {
        int amount = 0;
        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 이상의 숫자로 입력해주세요.");
        }
        if (!LottoConfig.DEFAULT.isValidPrice(amount)) {
            throw new IllegalArgumentException("[ERROR] 로또는 1장 이상 구매해주세요. 1장의 금액은 1,000원입니다.");
        }
    }

    public static void validateNumbers(String[] input) {
        if (LottoConfig.DEFAULT.isValidSize(input.length)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + LottoConfig.DEFAULT.getSize() + "개여야 합니다.");
        }
    }

    public static void validateToken(String token) {
        int number = 0;
        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요.");
        }
        if (LottoConfig.DEFAULT.isValidNumber(number)) {
            throw new IllegalArgumentException("[ERROR] 숫자의 범위는 1~45 입니다.");
        }
    }

    public static void validateContain(List<Integer> winningNumbers, int number) {
        if (winningNumbers.contains(number)) {
            throw new IllegalArgumentException("[ERROR] 중복된 숫자가 있습니다.");
        }
    }

}
