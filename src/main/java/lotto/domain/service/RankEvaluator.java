package lotto.domain.service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import lotto.domain.model.Lotto;
import lotto.domain.model.LottoTickets;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumber;

public class RankEvaluator {

    public Map<Rank, Integer> rankEvaluate(LottoTickets lottoTickets, WinningNumber winningNumber) {
        Map<Rank, Integer> rankCountMap = initializeRankCountMap();

        for (Lotto ticket : lottoTickets.getTickets()) {
            int matchCount = countMatch(ticket.getNumbers(), winningNumber.getNumbers());
            boolean bonusMatch = ticket.contains(winningNumber.getBonusNumber());

            Rank rank = Rank.valueOf(matchCount, bonusMatch);
            rankCountMap.put(rank, rankCountMap.get(rank) + 1);
        }

        return rankCountMap;
    }

    private Map<Rank, Integer> initializeRankCountMap() {
        Map<Rank, Integer> map = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            map.put(rank, 0);
        }
        return map;
    }

    private int countMatch(List<Integer> ticketNumbers, List<Integer> winningNumbers) {
        return (int) ticketNumbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }
}
