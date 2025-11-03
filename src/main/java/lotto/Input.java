package lotto;

import camp.nextstep.edu.missionutils.Console;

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
}
