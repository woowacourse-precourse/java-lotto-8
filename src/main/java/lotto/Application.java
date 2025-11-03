package lotto;

import lotto.domain.*;
import lotto.infra.RandomNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

public class Application {
    public static void main(String[] args) {
        PurchaseAmount amount = retryUntilValid(() -> PurchaseAmount.of(InputView.readPurchaseAmount()));
        int count = amount.ticketCount();
        OutputView.printPurchaseCount(count);

        NumberGenerator generator = new RandomNumberGenerator();
        List<Lotto> tickets = issueTickets(count, generator);
        OutputView.printTickets(tickets);

        WinningNumbers winning = retryUntilValid(InputView::readWinningNumbers);
        int bonus = retryUntilValid(InputView::readBonusNumber);
        winning = winning.withBonus(bonus);

        Result result = Result.from(tickets, winning);

        OutputView.printStatistics(result);
        BigDecimal yield = result.yield(amount.value());
        OutputView.printYield(yield);
    }

    private static List<Lotto> issueTickets(int count, NumberGenerator generator) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = new ArrayList<>(generator.generate6());
            Collections.sort(numbers);
            tickets.add(new Lotto(numbers));
        }
        return tickets;
    }

    private static <T> T retryUntilValid(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}