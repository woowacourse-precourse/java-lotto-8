package lotto.service;

import lotto.model.Lotto;
import lotto.model.LottoRank;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CalculateRank {

    public List<LottoRank> matchLotto(ArrayList<Lotto> lottoGroup, Lotto winningLotto, int bonusNumber) {
        return lottoGroup.stream()
                .map(lotto -> {
                    int matchCount = calculateMatchCount(lotto, winningLotto);
                    boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);
                    return LottoRank.valueOf(matchCount, bonusMatch);
                })
                .collect(Collectors.toList());
    }

    private int calculateMatchCount(Lotto lotto, Lotto winningLotto) {
        List<Integer> purchasedNumbers = lotto.getNumbers();
        List<Integer> winningLottos = winningLotto.getNumbers();

        return (int) purchasedNumbers.stream()
                .filter(winningLottos::contains)
                .count();
    }

    public long calculateLottoReturn(List<LottoRank> lottos) {
        long total = 0;
        for (LottoRank lotto : lottos) {
            total += lotto.getPrize();
        }
        return total;
    }

    public double calculateReturnRate(long totalPrize, int money) {
        if (money == 0) {
            return 0.0;
        }

        return (double) totalPrize / money * 100.0;
    }

    public Map<LottoRank, Long> calculateStats(List<LottoRank> ranks) {
        return ranks.stream()
                .collect(Collectors.groupingBy(
                        rank -> rank,
                        Collectors.counting()
                ));
    }
}
