package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.InputParser;
import lotto.util.Validator;

import java.util.List;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        int amount = Integer.parseInt(Console.readLine());
        return Validator.validatePurchaseAmount(amount);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        List<Integer> numbers = InputParser.parseWinningNumbers(input);
        return Validator.validateWinningNumbers(numbers);
    }

    public int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println("보너스 번호를 입력해 주세요.");
        int bonus = Integer.parseInt(Console.readLine());
        return Validator.validateBonusNumber(bonus, winningNumbers);
    }
}
