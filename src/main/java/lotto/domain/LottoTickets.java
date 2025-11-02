package lotto.domain;

import java.util.List;

public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public int getCount() {
        return tickets.size();
    }

    public List<Lotto> getTickets() {
        return tickets;
    }
}
