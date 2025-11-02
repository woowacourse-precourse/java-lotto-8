package lotto.service;

import lotto.Lotto;
import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.*;

public final class LottoGame {
    public void run() {
        Money money = readMoneyLoop();
        int count = money.countByPrice();

        List<Lotto> tickets = buy(count);
        OutputView.printBought(count, tickets);

        WinningNumbers winning = readWinningLoop();
        Map<Rank, Integer> stats = evaluate(tickets, winning);

        long total = totalPrize(stats);
        OutputView.printStatistics(stats, total, money.amount());
    }

    private Money readMoneyLoop() {
        while (true) {
            try { return InputView.readMoney(); }
            catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        }
    }

    private WinningNumbers readWinningLoop() {
        while (true) {
            try { return InputView.readWinning(); }
            catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        }
    }

    private List<Lotto> buy(int count) {
        List<Lotto> list = new ArrayList<>();
        LottoGenerator gen = new LottoGenerator();
        for (int i = 0; i < count; i++) list.add(gen.create());
        return list;
    }

    private Map<Rank, Integer> evaluate(List<Lotto> tickets, WinningNumbers winning) {
        Map<Rank, Integer> map = new EnumMap<>(Rank.class);
        for (Lotto t : tickets) {
            long match = t.getNumbers().stream().filter(winning::contains).count();
            boolean bonus = match == 5 && t.getNumbers().contains(winning.bonus());
            Rank rank = Rank.of(match, bonus);
            if (rank == Rank.MISS) continue;
            map.put(rank, map.getOrDefault(rank, 0) + 1);
        }
        return map;
    }

    private long totalPrize(Map<Rank, Integer> stats) {
        long sum = 0;
        for (Map.Entry<Rank, Integer> e : stats.entrySet())
            sum += (long) e.getKey().prize() * e.getValue();
        return sum;
    }
}