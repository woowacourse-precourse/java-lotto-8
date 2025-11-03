package lotto.domain;

import java.util.*;
public class LottoBundle {
    private final List<LottoTicket> tickets;


    public LottoBundle(List<LottoTicket> tickets) {
        if (tickets == null || tickets.isEmpty()) throw new IllegalArgumentException("[ERROR] 발행된 로또가 없습니다.");
        this.tickets = List.copyOf(tickets);
    }


    public List<LottoTicket> tickets() { return tickets; }
    public int size() { return tickets.size(); }
}