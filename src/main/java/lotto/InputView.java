package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static Integer readPurchaseAmount() {
        int ticketAmount, ticketCount;

        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String input = Console.readLine();

            try {
                InputValidator.isNullOrEmpty(input);
                ticketAmount = InputValidator.parseToInt(input);
                ticketCount = InputValidator.dividedByThousand(ticketAmount);
                return ticketCount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
