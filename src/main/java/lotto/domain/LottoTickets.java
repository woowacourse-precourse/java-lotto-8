package lotto.domain;

import lotto.Lotto;

import java.util.Collections;
import java.util.List;

public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public List<Lotto> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public int getSize() {
        return tickets.size();
    }

    public List<Rank> match(WinningLotto winningLotto) {
        return tickets.stream()
                .map(winningLotto::match)
                .toList();
    }
}
