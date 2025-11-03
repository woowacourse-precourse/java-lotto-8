package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.WinningNumbers;
import lotto.support.MoneyParser;
import lotto.support.MoneyValidator;

import java.util.Arrays;
import java.util.List;

public class InputView {

    public static int readMoney() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                int money = MoneyParser.parse(Console.readLine());
                MoneyValidator.validatePurchaseUnit(money);
                return money;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                System.out.println("\n당첨 번호를 입력해 주세요.");
                List<Integer> numbers = Arrays.stream(Console.readLine().split(","))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .toList();

                System.out.println("\n보너스 번호를 입력해 주세요.");
                int bonus = Integer.parseInt(Console.readLine());

                return new WinningNumbers(numbers, bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
