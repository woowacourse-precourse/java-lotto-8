package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private final InputParser inputParser;

    public InputView(InputParser inputParser) {
        this.inputParser = inputParser;
    }

    public int readAmountPaid() {
        int amountPaid = -1;
        do {
            System.out.println("구입금액을 입력해 주세요.");
            String amountPaidInput = Console.readLine();
            try {
                amountPaid = inputParser.parseAmountPaid(amountPaidInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (amountPaid == -1);

        return amountPaid;
    }

    public int[] readWinningNumbers() {
        int[] winningNumbers = null;
        do {
            System.out.println("당첨 번호를 입력해 주세요.");
            String winningNumbersInput = Console.readLine();
            try {
                winningNumbers = inputParser.parseWinningNumbers(winningNumbersInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (winningNumbers == null);

        return winningNumbers;
    }

    public int readBonusNumber() {
        int bonusNumber = -1;
        do {
            System.out.println("보너스 번호를 입력해 주세요.");
            String bonusNumberInput = Console.readLine();
            try {
                bonusNumber = inputParser.parseBonusNumber(bonusNumberInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (bonusNumber == -1);


        return bonusNumber;
    }
}
