package lotto.domain.lotto;

import lotto.domain.common.Quantity;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Lottos {
    private final LottoTickets lottoTickets;
    private final WinningLotto winningLotto;

    public Lottos(LottoTickets lottoTickets, WinningLotto winningLotto) {
        this.lottoTickets = lottoTickets;
        this.winningLotto = winningLotto;
    }

    public Map<WinningPlace, Quantity> winningPlaceStatistics() {
        return countByWinningPlace();
    }

    private Map<WinningPlace, Quantity> countByWinningPlace() {
        EnumMap<WinningPlace, Quantity> statistic = new EnumMap<>(WinningPlace.class);
        initZeroCounts(statistic);
        fillCounts(statistic);
        return statistic;
    }

    private void initZeroCounts(Map<WinningPlace, Quantity> statistic) {
        List<WinningPlace> winningPlaces = Arrays.stream(WinningPlace.values()).toList();
        winningPlaces.stream()
                .filter(winningPlace -> !winningPlace.isLastPlace())
                .forEach(winningPlace -> statistic.put(winningPlace, Quantity.zero()));
    }

    private void fillCounts(EnumMap<WinningPlace, Quantity> statistic) {
        lottoTickets.asList().stream()
                .map(this::computeMatchCount)
                .map(WinningPlace::findByMatchedNumber)
                .filter(winningPlace -> !winningPlace.isLastPlace())
                .forEach(winningPlace -> statistic.merge(winningPlace, Quantity.one(), Quantity::add));
    }

    private MatchCount computeMatchCount(LottoTicket lottoTicket) {
        int countMatches = winningLotto.countMatches(lottoTicket.value());
        int countMatchesIncludingBonus = winningLotto.countMatchesIncludingBonus(lottoTicket.value());
        return new MatchCount(countMatches, countMatchesIncludingBonus);
    }

}
