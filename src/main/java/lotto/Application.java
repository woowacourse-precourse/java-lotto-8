package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.println("구입금액을 입력해 주세요.");
            int purchaseAmount = readPurchaseAmount();

            int ticketCount = purchaseAmount / 1000;
            System.out.println("\n" + ticketCount + "개를 구매했습니다.");

            List<Lotto> lottos = LottoMachine.generateLottos(ticketCount);
            lottos.forEach(System.out::println);

            List<Integer> winningNumbers = InputView.readWinningNumbers();
            int bonusNumber = InputView.readBonusNumber(winningNumbers);

            Map<LottoResult, Integer> results = LottoGame.play(lottos, winningNumbers, bonusNumber);
            ResultView.printStatistics(results, purchaseAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println();
            main(args);
        }
    }

    private static int readPurchaseAmount() {
        try {
            int amount = Integer.parseInt(Console.readLine());

            if (amount % 1000 != 0 || amount <= 0) {
                throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
            }

            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }
}