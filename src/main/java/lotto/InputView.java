package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class InputView {

    public int lottoInput() {
        while (true) { // depth 2
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine();
                InputValidator.checkNumericSingle(input);
                int money = Integer.parseInt(input);
                if (money % 1000 != 0)
                    throw new IllegalArgumentException("[ERROR] 금액을 1000단위로 입력해야 합니다");
                return money;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Integer> winnerLotto() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = Console.readLine();
                return parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> parseWinningNumbers(String input) {
        String[] numbers = input.split(",");
        List<Integer> winningNumbers = new ArrayList<>();
        for (String num : numbers) {
            winningNumbers.add(parseSingleNumber(num));
        }
        InputValidator.checkSize(winningNumbers);
        InputValidator.checkDuplicate(winningNumbers);
        return winningNumbers;
    }

    private int parseSingleNumber(String num) {
        String trimmed = num.trim();
        InputValidator.checkNumericSingle(trimmed);
        int n = Integer.parseInt(trimmed);
        InputValidator.checkRange(n);
        return n;
    }

    public int bonusNumber() {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String input = Console.readLine();
                InputValidator.checkNumericSingle(input);
                int bonus = Integer.parseInt(input);
                InputValidator.checkRange(bonus);
                return bonus;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
