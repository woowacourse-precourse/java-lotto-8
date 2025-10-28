package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class InputView {

    public int lottoInput() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        InputValidator.checkNumeric(input);
        int chance = Integer.parseInt(input);
        if (chance % 1000 != 0)
            throw new IllegalArgumentException("[ERROR] 금액을 1000단위로 입력해야 합니다");
        return chance;
    }

    public List<Integer> winnerLotto() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        String[] numbers = input.split(",");
        List<Integer> winningNumbers = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            String num = numbers[i].trim();
            InputValidator.checkNumeric(num);
            int n = Integer.parseInt(num);
            InputValidator.checkRange(n);
            winningNumbers.add(n);
        }
        InputValidator.checkSize(winningNumbers);
        InputValidator.checkDuplicate(winningNumbers);
        return winningNumbers;
    }

    public int bonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        InputValidator.checkNumeric(input);
        int bonus = Integer.parseInt(input);
        InputValidator.checkRange(bonus);
        return bonus;
    }
}
