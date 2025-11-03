package lotto.Dto;

import java.util.ArrayList;
import java.util.List;

public record LottoTickets(List<Lotto> tickets) {
    public LottoTickets(List<Lotto> tickets) {
        this.tickets = new ArrayList<>(tickets); // 방어적 복사
    }

    @Override
    public List<Lotto> tickets() {
        return new ArrayList<>(tickets); // 방어적 복사
    }

    public int size() {
        return tickets.size();
    }
}