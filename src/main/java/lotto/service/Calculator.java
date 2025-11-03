package lotto.service;

import lotto.domain.Lotto;
import lotto.enums.Rank;
import lotto.record.Result;
import lotto.record.WinNumber;

import java.util.List;

public class Calculator {
    public Result evaluate(List<Lotto> tickets, WinNumber win) {
        Result result = new Result();
        for (Lotto t : tickets) {
            Rank rank = check(t, win);
            result.add(rank);
        }
        return result;
    }

    private Rank check(Lotto ticket, WinNumber winning) {
        int matches = (int) ticket.getNumbers().stream()
                .filter(winning.numbers()::contains)
                .count();
        boolean bonus = ticket.getNumbers().contains(winning.bonus());
        return Rank.from(matches, bonus);
    }
}
