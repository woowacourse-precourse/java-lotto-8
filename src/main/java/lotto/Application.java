package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static int purchasePrice;

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        userInput();
    }

    private static void userInputValidation(String price) {
        if (price.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private static void userInput() {
        while(true) {
            System.out.println("구입금액을 입력해 주세요.");
            String price = Console.readLine();
            try {
                userInputValidation(price);
                purchasePrice = Integer.parseInt(price);
                break;
            } catch (IllegalArgumentException e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }

}
