package lotto.service;

import lotto.model.LottoFeature;
import lotto.model.PurchaseAmount;
import lotto.model.Rank;
import lotto.model.lottonumber.Lotto;
import lotto.model.lottonumber.WinningLotto;
import lotto.util.RandomNumberPicker;

import java.util.List;
import java.util.stream.IntStream;

public class LottoService {
    public List<Lotto> issueTickets(final PurchaseAmount purchaseAmount) {
        return IntStream.range(0, purchaseAmount.calculateLottoAmount())
                .mapToObj(i -> Lotto.of(pickRandomSortedNumbers()))
                .toList();
    }

    public List<Rank> calculateRanks(final List<Lotto> userTicket, final WinningLotto winningLotto) {
        return userTicket.stream()
                .map(winningLotto::calculateRank)
                .toList();
    }

    public double calculateRateOfReturn(final List<Rank> ranks) {
        Double totalPrize = getTotalWinningAmount(ranks);
        return getRateOfReturn(ranks, totalPrize);
    }

    private List<Integer> pickRandomSortedNumbers() {
        List<Integer> numbers = RandomNumberPicker.pickRandomNumberInRange();
        return numbers.stream()
                .sorted(Integer::compareTo)
                .toList();
    }

    private Double getTotalWinningAmount(List<Rank> ranks) {
        return ranks.stream()
                .filter(rank -> rank != Rank.NONE)
                .map(Rank::getPrizeMoney)
                .reduce(0.0, Double::sum);
    }

    private double getRateOfReturn(List<Rank> ranks, Double totalPrize) {
        return (totalPrize / (LottoFeature.PRICE * ranks.size())) * 100;
    }
}
