package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.LottoValidator;
import lotto.util.Parser;

import java.util.List;

public class InputView {

    public static int getAmount() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            try {
                int amount = Parser.parseAmount(Console.readLine());
                LottoValidator.validateAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static List<Integer> getWinningNumbers() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                List<Integer> numbers = Parser.parseNumbers(Console.readLine());
                LottoValidator.validateNumbers(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static int getBonusNumber(List<Integer> numbers) {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                int bonusNumber = Parser.parseNumber(Console.readLine());
                LottoValidator.validateBonusNumber(numbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
