package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class InputView {

    public static int inputPurchasePrice() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine();

                return Validator.validatePrice(input);

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static List<Integer> inputLottoNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String input = Console.readLine();

        return Validator.validateNumbers(input);
    }

    public static Integer inputBonusNumber(List<Integer> lotto) {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = Console.readLine();

        return Validator.validateNumber(input);
    }
}
