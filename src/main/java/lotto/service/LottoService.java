package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoService {

    public Lottos issueLottos(PurchaseAmount purchaseAmount) {
        int lottoCount = purchaseAmount.getLottoCount();
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottoList.add(generateLotto());
        }
        return new Lottos(lottoList);
    }

    private Lotto generateLotto() {
        List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
        return new Lotto(numbers);
    }

    public Map<Rank, Integer> calculateStatistics(Lottos userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            if (rank != Rank.MISS) {
                statistics.put(rank, 0);
            }
        }

        for (Lotto lotto : userLottos.getLottos()) {
            Rank rank = winningLotto.calculateRank(lotto);
            if (rank != Rank.MISS) {
                statistics.put(rank, statistics.get(rank) + 1);
            }
        }
        return statistics;
    }

    public double calculateProfitRate(Map<Rank, Integer> statistics, int purchaseAmount) {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
            totalPrize += (long) entry.getKey().getPrize() * entry.getValue();
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }

        return ((double) totalPrize / purchaseAmount) * 100.0;
    }
}