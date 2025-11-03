package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        try {
            int purchaseAmount = readPurchaseAmount();
            List<Lotto> lottos = generateLottos(purchaseAmount);
            printPurchaseInfo(lottos);

            WinningLotto winningLotto = readWinningNumbers();
            int bonusNumber = readBonusNumber(winningLotto);
            WinningLotto finalWinningLotto = createFinalWinningLotto(winningLotto, bonusNumber);

            LottoResults results = new LottoResults(lottos, finalWinningLotto);
            printResults(results);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                int amount = Integer.parseInt(input);
                LottoPurchase purchase = new LottoPurchase(amount);
                return purchase.getCount();
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 올바른 숫자를 입력해 주세요.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Lotto> generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(LottoGenerator.generate());
        }
        return lottos;
    }

    private static void printPurchaseInfo(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    private static WinningLotto readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return WinningLotto.parse(input, 0);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 올바른 숫자를 입력해 주세요.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readBonusNumber(WinningLotto winningLotto) {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 올바른 숫자를 입력해 주세요.");
            }
        }
    }

    private static WinningLotto createFinalWinningLotto(WinningLotto winningLotto, int bonusNumber) {
        List<Integer> numbers = winningLotto.getNumbers().getNumbers();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numbers.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(numbers.get(i));
        }
        return WinningLotto.parse(sb.toString(), bonusNumber);
    }

    private static void printResults(LottoResults results) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printRankInfo(results, Rank.FIFTH);
        printRankInfo(results, Rank.FOURTH);
        printRankInfo(results, Rank.THIRD);
        printRankInfoWithBonus(results, Rank.SECOND);
        printRankInfo(results, Rank.FIRST);
        System.out.println("총 수익률은 " + String.format("%.1f", results.getProfitRate()) + "%입니다.");
    }

    private static void printRankInfo(LottoResults results, Rank rank) {
        int count = results.getRankCount(rank);
        String message = rank.equals(Rank.FIRST)
                ? String.format("6개 일치 (%,d원) - %d개", rank.getPrize(), count)
                : String.format("%d개 일치 (%,d원) - %d개", 6 - rank.ordinal(), rank.getPrize(), count);
        System.out.println(message);
    }

    private static void printRankInfoWithBonus(LottoResults results, Rank rank) {
        int count = results.getRankCount(rank);
        String message = String.format("5개 일치, 보너스 볼 일치 (%,d원) - %d개", rank.getPrize(), count);
        System.out.println(message);
    }
}