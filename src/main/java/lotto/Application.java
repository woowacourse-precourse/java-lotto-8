package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        try {
            // 1. 구입 금액 입력
            PurchaseAmount purchaseAmount = inputPurchaseAmount();

            // 2. 로또 생성
            LottoMachine lottoMachine = new LottoMachine(purchaseAmount.getLottoCount());
            List<Lotto> purchasedLottos = lottoMachine.getLottos();
            printPurchasedLottos(purchasedLottos);

            // 3. 당첨 번호 입력
            Lotto winningNumbers = inputWinningNumbers();

            // 4. 보너스 번호 입력
            int bonusNumber = inputBonusNumber();
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            // 5. 당첨 통계 계산
            LottoChecker checker = new LottoChecker(winningLotto);
            LottoStatistics statistics = checker.calculateStatistics(purchasedLottos);

            // 6. 결과 출력
            printStatistics(statistics);
            printProfitRate(purchaseAmount, statistics);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    private static PurchaseAmount inputPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
        int amount = Integer.parseInt(input);
        return new PurchaseAmount(amount);
    }

    private static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    private static List<Integer> parseNumbers(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }

    private static Lotto inputWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        List<Integer> numbers = parseNumbers(input);
        return new Lotto(numbers);
    }

    private static int inputBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 보너스숫자는 숫자여야 합니다.");
        }
        return Integer.parseInt(input);
    }

    private static void printStatistics(LottoStatistics statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + statistics.getCount(Prize.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + statistics.getCount(Prize.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + statistics.getCount(Prize.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + statistics.getCount(Prize.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + statistics.getCount(Prize.FIRST) + "개");
    }

    private static void printProfitRate(PurchaseAmount purchaseAmount, LottoStatistics statistics) {
        double profitRate = purchaseAmount.calculateProfitRate(statistics.getTotalPrize());
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}
