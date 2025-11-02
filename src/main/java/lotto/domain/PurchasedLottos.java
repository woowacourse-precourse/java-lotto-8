package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class PurchasedLottos {

    private final List<Lotto> purchasedLottos = new ArrayList<>();

    public PurchasedLottos(PurchaseAmount purchaseAmount) {
        generateLottos(purchaseAmount.getLottoCount());
    }

    private void generateLottos(int lottoCount) {
        for (int i = 0; i < lottoCount; i++) {
            List<Integer> numbers = new ArrayList<>(
                    Randoms.pickUniqueNumbersInRange(Lotto.LOTTO_NUMBER_MIN, Lotto.LOTTO_NUMBER_MAX,
                            Lotto.LOTTO_NUMBER_COUNT));
            purchasedLottos.add(new Lotto(numbers));
        }
    }

    public LottoResult calculateStatistics(WinningLotto winningLotto) {
        Map<LottoRank, Integer> rankCounts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            rankCounts.put(rank, 0); // 초기화
        }

        for (Lotto purchasedLotto : purchasedLottos) {
            LottoRank rank = winningLotto.calculateRank(purchasedLotto);
            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }

        return new LottoResult(rankCounts);
    }


    public List<Lotto> getPurchasedLottos() {
        return purchasedLottos;
    }
}
