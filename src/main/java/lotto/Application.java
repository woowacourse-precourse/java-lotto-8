package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    static final int LOTTO_PRICE = 1000;

    public static void main(String[] args) {
        int amount = getAmount();
        int lottoCount = getLottoCount(amount);
    }

    static int getAmount() {
        String input = Console.readLine();
        validateAmount(input);
        return Integer.parseInt(input);
    }

    private static void validateAmount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 금액을 입력해주세요.");
        }
        int amount = 0;
        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 이상의 숫자로 입력해주세요.");
        }
        if (amount < LOTTO_PRICE || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또는 1장 이상 구매해주세요. 1장의 금액은 1,000원입니다.");
        }
    }

    private static int getLottoCount(int amount) {
        return amount/LOTTO_PRICE;
    }
}
