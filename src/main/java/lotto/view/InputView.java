package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.util.InputValidator;

public class InputView {
    public static Long purchase() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String value = Console.readLine();
                InputValidator.validatePurchase(value);
                return InputValidator.parsePurchaseAmount(value);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static List<Integer> winningNumbers() {
        while (true) {
            try {
                System.out.println();
                System.out.println("당첨 번호를 입력해 주세요.");
                String value = Console.readLine();
                List<Integer> numbers = InputValidator.parseNumbers(value);
                InputValidator.validateDuplicateLottoWinningNumbers(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static Integer bonusNumber(List<Integer> lottoNumbers) {
        while (true) {
            try {
                System.out.println();
                System.out.println("보너스 번호를 입력해 주세요.");
                String value = Console.readLine();
                InputValidator.validateNumber(value, "보너스");
                Integer bonusNumber = InputValidator.parseBonusNumber(value);
                InputValidator.validateDuplicateBonusNumber(lottoNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
