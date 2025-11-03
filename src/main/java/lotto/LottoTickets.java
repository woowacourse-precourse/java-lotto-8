package lotto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public Map<Rank, Long> calculateWinningStatistics(WinningLotto winningLotto) {
        return tickets.stream()
                .map(winningLotto::determineRank)
                .collect(Collectors.groupingBy(rank -> rank, Collectors.counting()));
    }

    public int getSize() {
        return tickets.size();
    }

    public List<Lotto> getTickets() {
        return tickets;
    }
}