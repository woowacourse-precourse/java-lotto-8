package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        int amount = getAmount();
    }

    static int getAmount() {
        String input = Console.readLine();
        validateAmount(input);
        return Integer.parseInt(Console.readLine());
    }

    private static void validateAmount(String input) {
        int amount = 0;
        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 이상의 숫자로 입력해주세요.");
        }
    }
}
