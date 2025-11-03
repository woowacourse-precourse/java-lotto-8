package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        LottoMachine lottoMachine = new LottoMachine();
        
        PurchaseAmount purchaseAmount = createPurchaseAmount(inputView);
        Lottos lottos = lottoMachine.issueMultiple(purchaseAmount.getLottoCount());
        
        System.out.println();
        System.out.println(lottos.getCount() + "개를 구매했습니다.");
        printLottos(lottos);
        
        List<Integer> winningNumbers = inputView.readWinningNumbers();
        new Lotto(winningNumbers);
        BonusNumber bonusNumber = createBonusNumber(inputView, winningNumbers);
        
        WinningStatistics statistics = new WinningStatistics(
                lottos,
                winningNumbers,
                bonusNumber.getNumber(),
                purchaseAmount.getAmount()
        );
        
        System.out.println();
        System.out.println("[당첨 통계 확인]");
        for (Rank rank : Rank.values()) {
            if (rank != Rank.NONE) {
                System.out.println(rank.name() + ": " + statistics.countByRank(rank) + "개");
            }
        }
        System.out.println("총 당첨 금액: " + statistics.getTotalPrize() + "원");
        System.out.println("총 수익률은 " + statistics.calculateProfitRate() + "%입니다.");
    }

    private static PurchaseAmount createPurchaseAmount(InputView inputView) {
        int amount = inputView.readPurchaseAmount();
        return new PurchaseAmount(amount);
    }

    private static BonusNumber createBonusNumber(InputView inputView, List<Integer> winningNumbers) {
        int number = inputView.readBonusNumber();
        return new BonusNumber(number, winningNumbers);
    }

    private static void printLottos(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> sortedNumbers = lotto.getNumbers().stream()
                    .sorted()
                    .toList();
            System.out.println(sortedNumbers);
        }
    }
}
