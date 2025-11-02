package lotto;

import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.domain.Rank;
import lotto.view.InputView;
import lotto.util.Parser;
import lotto.domain.LottoGenerator;
import lotto.domain.Lotto;
import lotto.view.OutputView;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;


public class Application {
    public static void main(String[] args) {
        PurchaseAmount amount = readPurchaseAmount();
        List<Lotto> tickets = LottoGenerator.generate(amount);
        OutputView.printPurchased(tickets);

        WinningNumbers winning = readWinningNumbers();

        Map<Rank, Integer> stats = evaluate(tickets, winning);
        OutputView.printStatistics(stats, amount.value());
    }

    private static PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                String line = InputView.readPurchaseAmountLine();
                int raw = Parser.parseValidatedInt(line);
                return new PurchaseAmount(raw);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private static WinningNumbers readWinningNumbers() {
        List<Integer> numbers;
        while (true) {
            try {
                List<Integer> raw = Parser.parseToIntList(InputView.readWinningNumbersLine());
                new Lotto(raw);
                numbers = raw;
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage().replace("로또 번호", "당첨 번호"));
            }
        }

        while (true) {
            try {
                int bonus = Parser.parseValidatedInt(InputView.readBonusNumberLine());
                return new WinningNumbers(numbers, bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Map<Rank, Integer> evaluate(List<Lotto> tickets, WinningNumbers winning) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) counts.put(r, 0);
        for (Lotto t : tickets) {
            int match = winning.matchCount(t);
            boolean bonus = winning.isBonusMatched(t);
            Rank rank = Rank.of(match, bonus);
            counts.put(rank, counts.get(rank) + 1);
        }
        return counts;
    }
}