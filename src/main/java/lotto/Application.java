package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        Chaser chaser = new Chaser();

        int purchaseAmount = inputPurchaseAmount();
        int lottoCount = chaser.purchaseLotto(purchaseAmount);
        chaser.tryToLotto(lottoCount);

        List<Integer> winningNumbers = inputWinningNumbers();
        int bonusNumber = inputBonusNumber();

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        printWinningStatistics(chaser, winningLotto, purchaseAmount);
    }

    private static int inputPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Integer.parseInt(Console.readLine());
    }

    private static List<Integer> inputWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();

        List<Integer> numbers = new ArrayList<>();
        String[] tokens = input.split(",");
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }

    private static int inputBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Integer.parseInt(Console.readLine());
    }

    private static void printWinningStatistics(Chaser chaser, WinningLotto winningLotto, int purchaseAmount) {
        List<LottoResult> results = chaser.compareWith(winningLotto);

        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        printResultCount(results, LottoResult.FIFTH);
        printResultCount(results, LottoResult.FOURTH);
        printResultCount(results, LottoResult.THIRD);
        printResultCount(results, LottoResult.SECOND);
        printResultCount(results, LottoResult.FIRST);

        double returnRate = chaser.calculateReturnRate(results, purchaseAmount);
        System.out.println("총 수익률은 " + returnRate + "%입니다.");
    }

    private static void printResultCount(List<LottoResult> results, LottoResult targetResult) {
        long count = results.stream()
                .filter(result -> result == targetResult)
                .count();

        String message = formatResultMessage(targetResult);
        System.out.println(message + " - " + count + "개");
    }

    private static String formatResultMessage(LottoResult result) {
        if (result == LottoResult.SECOND) {
            return "5개 일치, 보너스 볼 일치 (30,000,000원)";
        }
        return result.getMatchCount() + "개 일치 (" + formatPrize(result.getPrize()) + "원)";
    }

    private static String formatPrize(int prize) {
        return String.format("%,d", prize);
    }
}