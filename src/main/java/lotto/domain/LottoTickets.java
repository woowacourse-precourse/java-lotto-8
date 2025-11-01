package lotto.domain;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.EnumMap;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;


public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public int size() {
        return tickets.size();
    }

    public Map<Rank, Long> calculateWinningResults(WinningLotto winning) {
        Map<Rank, Long> winningResults = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values())
                .forEach(rank -> winningResults.put(rank, 0L));

        Map<Rank, Long> actualCounts = tickets.stream()
                .map(winning::determineRank)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        winningResults.putAll(actualCounts);
        return Collections.unmodifiableMap(winningResults);
    }

    public List<Lotto> getTickets() {
        return Collections.unmodifiableList(tickets);
    }
}
