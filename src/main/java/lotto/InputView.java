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
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .toList();

                return new Lotto(winnerNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static int getBonusNumber(Lotto winner) {
        while(true) {
            try{
                System.out.println("보너스 번호를 입력해 주세요.");
                String input = Console.readLine().trim();

                validBonusNumber(input, winner);

                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void validPurchasePrice(String purchasePrice) {

        validNumber(purchasePrice);

        int price = Integer.parseInt(purchasePrice);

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
            validNumber(numStr.trim());

            int num = Integer.parseInt(numStr.trim());

            if (num < 1 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 번호는 1과 45 사이여야 합니다.");
            }
        }
    }

    private static void validBonusNumber(String input, Lotto winner) {
        validNumber(input);

        int num = Integer.parseInt(input);

        if (num < 1 || num > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1과 45 사이여야 합니다.");
        }

        if (winner.getNumbers().contains(num)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static void validNumber(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자여야 합니다.");
        }
    }
}
