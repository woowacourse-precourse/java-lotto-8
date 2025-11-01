package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {
    public static Integer readPurchaseAmount() {
        int ticketAmount, ticketCount;

        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String input = Console.readLine();

            try {
                InputValidator.isNullOrEmpty(input);
                ticketAmount = InputValidator.parseToInt(input);
                ticketCount = InputValidator.dividedByThousand(ticketAmount);
                return ticketCount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static Lotto readWinningLotto() {
        while (true) {
            System.out.println("\n당첨 번호를 입력해 주세요.");
            String input = Console.readLine();
            try {
                return new Lotto(parseWinningNumbers(input));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> parseWinningNumbers(String input) {
        InputValidator.isNullOrEmpty(input);
        List<String> tokens = InputValidator.parseWithComma(input);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int num = InputValidator.parseToInt(token);
            InputValidator.isOutOfRange(num);
            numbers.add(num);
        }
        return numbers;
    }

    public static Integer readBonusLotto(Lotto winningLotto) {
        int bonusLotto;
        while(true){
            System.out.println("보너스 번호를 입력해 주세요.");
            String input = Console.readLine();

            try{
                InputValidator.isNullOrEmpty(input);
                bonusLotto = InputValidator.parseToInt(input);
                InputValidator.isOutOfRange(bonusLotto);
                Lotto.validateBonusNotInWinning(winningLotto, bonusLotto);
                return bonusLotto;
            }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
