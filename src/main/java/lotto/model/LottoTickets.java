package lotto.model;

import lotto.error.ErrorMessages;

import java.util.List;

public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessages.EMPTY_LOTTO_TICKET_LIST);
        }
        this.tickets = List.copyOf(tickets);
    }

    public List<Lotto> asList() { return tickets; }
    public int size() { return tickets.size(); }
}
