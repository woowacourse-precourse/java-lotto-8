package lotto;

import java.util.List;

public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public int getSize() {
        return tickets.size();
    }

    public List<Lotto> getTickets() {
        return tickets;
    }

    public LottoResult match(WinningLotto winningLotto) {
        LottoResult result = new LottoResult();
        tickets.forEach(ticket -> result.addRank(winningLotto.match(ticket)));
        return result;
    }
}