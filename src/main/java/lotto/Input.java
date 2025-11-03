package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class Input {

    public static Integer readBudget() {
        Integer budget = null;
        while (true) {
            try {
                System.out.println(Prompt.INPUT_BUDGET.getMessage());
                String inputBudget = Console.readLine();
                budget = parseBudget(inputBudget);
                validateBudget(budget);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }
            break;
        }
        return budget;
    }

    private static int parseBudget(String inputBudget) {
        try {
            return Integer.parseInt(inputBudget);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자 형태여야합니다.");
        }
    }

    private static void validateBudget(int budget) {
        if (budget <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 0원보다 커야합니다.");
        }
        if(budget % 1000 != 0){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public static List<Integer> readWinningNumbers() {
        List<Integer> winningNumbers = null;
        while (true) {
            try {
                System.out.println(Prompt.INPUT_WINNING_NUMBERS.getMessage());
                String inputWinningNumbers = Console.readLine();
                winningNumbers = parserWinningNumbers(inputWinningNumbers);
                validateWinningNumbers(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }
            break;
        }
        return winningNumbers;
    }

    private static List<Integer> parserWinningNumbers(String input){
        return Arrays.stream(input.split(","))
                .map(Input::parserInt)
                .toList();
    }

    private static int parserInt(String input){
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 잘못된 당첨번호 형식입니다.");
        }
    }

    private static void validateWinningNumbers(List<Integer> winningNumbers) {
        if(winningNumbers.size() != 6){
            throw new IllegalArgumentException("[ERROR] 당첨 번호의 개수는 6개여야 합니다..");
        }
        for (Integer number : winningNumbers) {
            if(number < 1 || number > 45){
                throw new IllegalArgumentException("[ERROR] 당첨 번호의 범위는 1~45입니다.");
            }
        }
    }
}
