package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    private static int purchasePrice;
    private static int ticket;
    private static List<Lotto> lottos = new ArrayList<>();

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        userInput();
        purchaseLotto(purchasePrice);
        lottoTicket();
        printLotto();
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

}
