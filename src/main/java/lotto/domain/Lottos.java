package lotto.domain;

import java.util.Collections;
import java.util.List;

public class Lottos {
    private final List<Lotto> tickets;

    public Lottos(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public List<Lotto> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public int size() {
        return tickets.size();
    }

    public Result evaluate(WinningNumbers winning) {
        Result result = new Result();
        for (Lotto lotto : tickets) {
            int match = lotto.countMatch(winning);
            boolean bonus = lotto.contains(winning.getBonus());
            Rank rank = Rank.of(match, bonus);
            result.add(rank);
        }
        return result;
    }
}