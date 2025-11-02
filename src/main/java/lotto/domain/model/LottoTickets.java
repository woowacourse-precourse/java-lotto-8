package lotto.domain.model;

import java.util.Collections;
import java.util.List;

import lotto.util.ErrorMessage;

public class LottoTickets {

    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        validate(tickets);
        this.tickets = List.copyOf(tickets); // 불변 리스트로 저장
    }

    private void validate(List<Lotto> tickets) {
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_TICKETS_EMPTY.getMessage());
        }
    }

    public List<Lotto> getTickets() {
        return tickets;
    }

    public int size() {
        return tickets.size();
    }
}
