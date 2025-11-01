package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public static int getPurchasePrice() {
        while(true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine();

                validPurchasePrice(input);

                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static Lotto getWinner() {
        while(true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = Console.readLine();

                validWinnerNumbers(input);

                List<Integer> winnerNumbers = Arrays.stream(input.split(","))
                        .map(Integer::parseInt)
                        .toList();

                return new Lotto(winnerNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void validPurchasePrice(String purchasePrice) {

        int price = 0;
        try {
            price = Integer.parseInt(purchasePrice);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 유효한 숫자를 입력해주세요.");
        }

        if (price < 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 음수일 수 없습니다.");
        }

        if (price % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private static void validWinnerNumbers(String input) {

        String[] numbers = input.split(",");

        if (numbers.length != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        for (String numStr : numbers) {
            numStr = numStr.trim();

            int num;
            try {
                num = Integer.parseInt(numStr);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 모든 번호는 숫자여야 합니다.");
            }

            if (num < 1 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 번호는 1과 45 사이여야 합니다.");
            }
        }
    }
}
