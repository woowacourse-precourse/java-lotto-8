package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            int purchaseAmount = readPurchaseAmount();
            int lottoCount = InputValidator.getLottoCount(purchaseAmount);
            List<Lotto> lottos = LottoGenerator.generateMultiple(lottoCount);

            printLottoPurchase(lottoCount, lottos);

            Lotto winningLotto = readWinningNumbers();
            int bonusNumber = readBonusNumber(winningLotto);

            WinningResult result = new WinningResult(lottos, winningLotto, bonusNumber, purchaseAmount);
            printWinningStatistics(result);
        } finally {
            Console.close();
        }
    }

    private static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return InputValidator.validatePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Lotto readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return InputValidator.parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readBonusNumber(Lotto winningLotto) {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return InputValidator.validateBonusNumber(input, winningLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void printLottoPurchase(int lottoCount, List<Lotto> lottos) {
        System.out.println("\n" + OutputFormatter.formatLottoCount(lottoCount));
        for (Lotto lotto : lottos) {
            System.out.println(OutputFormatter.formatLottoNumbers(lotto));
        }
    }

    private static void printWinningStatistics(WinningResult result) {
        System.out.println("\n" + OutputFormatter.formatWinningStatistics(result.getRankCount()));
        double returnRate = result.calculateReturnRate();
        System.out.println(OutputFormatter.formatReturnRate(returnRate));
    }
}
