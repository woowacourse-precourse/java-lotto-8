package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WinLottery {

    Map<LottoRank, Integer> winCalculate = new EnumMap<>(LottoRank.class);

    public WinLottery() {
        for (LottoRank rank : LottoRank.values()) {
            winCalculate.put(rank, 0);
        }
    }

    public void calculate(List<Lotto> lottos, Lotto lotto, int bonusNumber) {
        for (Lotto l : lottos) {
            int matchCount = l.countMatchingNumbers(lotto.getSortedLottoNumbers());
            boolean hasBonus = l.getSortedLottoNumbers().contains(bonusNumber);

            LottoRank rank = LottoRank.valueOf(matchCount, hasBonus);
            winCalculate.put(rank, winCalculate.get(rank) + 1);
        }
    }

    public Map<LottoRank, Integer> getResult() {
        return winCalculate;
    }

    public int getTotalPrize() {
        return winCalculate.entrySet().stream()
                .mapToInt(e -> e.getKey().getPrize() * e.getValue())
                .sum();

    }

    public double getProfitRate(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            return 0.0;
        }
        return Math.round((getTotalPrize() * 1000.0 / purchaseAmount)) / 10.0;
    }
}
