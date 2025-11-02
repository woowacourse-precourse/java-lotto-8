package lotto.app;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoBundle;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.util.NumberParser;
import lotto.util.NumberValidator;
import lotto.util.RetryHandler;
import lotto.view.InputView;
import lotto.view.OutputView;

public final class LottoGame {

    private static final int LOTTO_PRICE = 1_000;

    public LottoGame() {}

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        int ticketCount = purchaseAmount / LOTTO_PRICE;

        LottoBundle bundle = LottoIssuer.issue(ticketCount);
        OutputView.printPurchaseCount(ticketCount);
        OutputView.printTickets(bundle.tickets());

        WinningNumbers winningNumbers = readWinningNumbers();

        OutputView.printStatisticsHeader();
        int[] rankCount = countRanks(bundle, winningNumbers);
        OutputView.printWinningStatistics(rankCount);

        int totalPrize = calculateTotalPrize(rankCount);
        OutputView.printEarningsRate(totalPrize, purchaseAmount);
    }

    /**
     * 입력
     */
    private int readPurchaseAmount() {
        return RetryHandler.retryOnInvalidInput(() -> {
            OutputView.askCharge();
            int amount = NumberParser.toInt(InputView.readLine());
            NumberValidator.validateCharge(amount);
            return amount;
        });
    }

    private WinningNumbers readWinningNumbers() {
        List<Integer> numbers = readWinningSix();
        int bonus = readBonus(numbers);
        return new WinningNumbers(numbers, bonus);
    }

    private List<Integer> readWinningSix() {
        return RetryHandler.retryOnInvalidInput(() -> {
            OutputView.askWinningNumbers();
            List<Integer> numbers = NumberParser.parse(InputView.readLine());
            NumberValidator.validateWinningNumbers(numbers);
            return numbers;
        });
    }

    private int readBonus(List<Integer> winningNumbers) {
        return RetryHandler.retryOnInvalidInput(() -> {
            OutputView.askBonusNumber();
            int bonus = NumberParser.toInt(InputView.readLine());
            NumberValidator.validateBonusNumber(winningNumbers, bonus);
            return bonus;
        });
    }

    /**
     * 도메인
     */
    private int[] countRanks(LottoBundle bundle, WinningNumbers winningNumbers) {
        int[] rankCount = new int[Rank.values().length];

        for (Lotto ticket : bundle.tickets()) {
            int matchCount = (int) ticket.numbers().stream()
                    .filter(winningNumbers.numbers()::contains)
                    .count();

            boolean bonusMatched = winningNumbers.isBonusMatched(ticket.numbers());
            Rank rank = Rank.of(matchCount, bonusMatched);
            if (rank == null) continue;

            rankCount[rank.ordinal()]++;
        }
        return rankCount;
    }

    private int calculateTotalPrize(int[] rankCount) {
        int total = 0;
        Rank[] ranks = Rank.values();

        for (int i = 0; i < ranks.length; i++) {
            total += rankCount[i] * ranks[i].prize();
        }
        return total;
    }
}
