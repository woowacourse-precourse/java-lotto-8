package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.validator.Validator;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public static int readPurchaseBill() {
        System.out.println("구입 금액을 입력해 주세요.");

        // 입력 + validate -> validate문에서 발생시킨 Exception 그대로 전달
        return Validator.validatePurchaseBill(Console.readLine());
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자만 입력해야 합니다.");
        }
    }

    public static int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        try {
            return Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }
}
