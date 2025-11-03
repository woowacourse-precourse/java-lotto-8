package lotto.presentation;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    public static long input() {
        System.out.println("구입금액을 입력해 주세요.");
        try {
            long amount = Long.parseLong(Console.readLine());

            if (amount < 0) {
                throw new IllegalArgumentException("[ERROR] 구입금액은 0보다 커야 합니다.");
            }

            if (amount % 1000 != 0) {
                throw new IllegalArgumentException("[ERROR] 구입금액은 1000원 단위여야 합니다.");
            }

            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력값은 숫자여야 합니다.");
        }
    }
}
