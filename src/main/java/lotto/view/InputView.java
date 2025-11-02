package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.LottoNumberParser;

public class InputView {
    public int inputAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine();

                if (input.isEmpty()) {
                    throw new IllegalArgumentException("[ERROR] 구입금액이 비어 있습니다.\n");
                }
                int amount = Integer.parseInt(input);
                if (amount < 1000 || amount % 1000 != 0) {
                    throw new IllegalArgumentException("[ERROR] 1000원 단위의 금액을 입력해야 합니다.\n");
                }
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String inputNumbers() {
        System.out.println();
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String numbers = Console.readLine();

                if (numbers == null || numbers.isEmpty()) {
                    throw new IllegalArgumentException("[ERROR] 당첨 번호가 비어 있습니다.\n");
                }
                if (!numbers.matches("^[0-9,]+$")) {
                    throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 쉼표(,)만 포함해야 합니다.\n");
                }

                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int inputBonusNumber() {
        System.out.println();
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String input = Console.readLine();

                if (input.isEmpty()) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호가 비어 있습니다.\n");
                }
                int bonusNumber = Integer.parseInt(input);

                if (bonusNumber < 1 || bonusNumber > 45) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.\n");
                }

                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
