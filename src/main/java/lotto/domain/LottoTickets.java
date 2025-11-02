package lotto.domain;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoTickets {
    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public WinningStatistics generateStatistics(WinningNumbers winningNumbers) {
        Map<Rank, Integer> statistics = initializeStatistics();
        countWinningRanks(winningNumbers, statistics);
        return WinningStatistics.from(statistics);
    }

    private Map<Rank, Integer> initializeStatistics() {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
        return statistics;
    }

    private void countWinningRanks(WinningNumbers winningNumbers, Map<Rank, Integer> statistics) {
        for (Lotto ticket : tickets) {
            Rank rank = determineRank(ticket, winningNumbers);
            statistics.put(rank, statistics.get(rank) + 1);
        }
    }

    private Rank determineRank(Lotto ticket, WinningNumbers winningNumbers) {
        int matchCount = winningNumbers.countMatches(ticket);
        boolean bonusMatch = winningNumbers.matchesBonus(ticket);
        return Rank.valueOf(matchCount, bonusMatch);
    }

    public int getCount() {
        return tickets.size();
    }

    public List<Lotto> getTickets() {
        return Collections.unmodifiableList(tickets);
    }
}
