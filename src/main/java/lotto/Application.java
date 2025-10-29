package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    private static int purchasePrice;
    private static int ticket;
    private static List<Lotto> lottos = new ArrayList<>();
    private static List<Integer> winnings = new ArrayList<>();

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        userInput();
        purchaseLotto(purchasePrice);
        lottoTicket();
        printLotto();
        winningNumberInput();
    }

    private static void userInputValidation(String price) {
        if (price.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private static void userInput() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String price = Console.readLine();
            try {
                userInputValidation(price);
                purchasePrice = Integer.parseInt(price);
                break;
            } catch (IllegalArgumentException e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static void purchaseLotto(int purchasePrice) {
        ticket = purchasePrice / 1000;
        System.out.println(ticket + "개를 구매했습니다.");
    }

    private static void lottoTicket() {
        for (int i = 0; i < ticket; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottos.add(new Lotto(numbers));
        }
    }

    private static void printLotto() {
        for (Lotto lotto : lottos) {
            lotto.print();
        }
    }

    private static void numberValidation(List<Integer> winningNumbers) {
        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        long count = winningNumbers.stream().distinct().count();
        if (count != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 유일한 숫자여야 합니다.");
        }

        for (Integer winningNumber : winningNumbers) {
            if (winningNumber < 1 || winningNumber > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1 ~ 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static List<Integer> parsingWinningNumber(String inputWinningNumbers) {
        String[] splitWinningNumbers = inputWinningNumbers.split(",");
        List<Integer> winningNumbers = Arrays.stream(splitWinningNumbers)
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
        numberValidation(winningNumbers);

        return winningNumbers;
    }

    private static void winningNumberInput() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String inputWinningNumbers = Console.readLine();
            try {
                winnings = parsingWinningNumber(inputWinningNumbers);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 당첨 번호는 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
