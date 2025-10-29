package lotto.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinLotto;
import lotto.service.support.LottoGenerator;

public class LottoService {

    private final LottoGenerator lottoGenerator;

    public LottoService(LottoGenerator lottoGenerator) {
        this.lottoGenerator = lottoGenerator;
    }

    public List<Lotto> issueLottos(PurchaseAmount amount) {
        int count = amount.getCountOfTickets();
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(lottoGenerator.generate());
        }
        return lottos;
    }

    public WinLotto createWinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        return new WinLotto(winningNumbers, bonusNumber);
    }

    public LottoResult createResult(List<Lotto> userLottos, WinLotto winLotto, PurchaseAmount amount) {
        EnumMap<Rank, Integer> rankCount = evaluateAll(userLottos, winLotto);
        long totalPrize = calculateTotalPrize(rankCount);
        double yield = calculateYieldPercent(totalPrize, amount);
        return new LottoResult(rankCount, yield);
    }

    private EnumMap<Rank, Integer> evaluateAll(List<Lotto> userLottos, WinLotto winLotto) {
        EnumMap<Rank, Integer> rankCountMap = initRankCountMap();

        for (Lotto lotto : userLottos) {
            Rank rank = evaluateOne(lotto, winLotto);
            rankCountMap.put(rank, rankCountMap.get(rank) + 1);
        }

        return rankCountMap;
    }

    private EnumMap<Rank, Integer> initRankCountMap() {
        EnumMap<Rank, Integer> map = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            map.put(r, 0);
        }
        return map;
    }

    private Rank evaluateOne(Lotto lotto, WinLotto winLotto) {
        int matchCount = lotto.countMatch(winLotto.getWinningNumbers());
        boolean bonusMatched = lotto.contains(winLotto.getBonusNumber());
        return Rank.of(matchCount, bonusMatched);
    }

    public long calculateTotalPrize(EnumMap<Rank, Integer> rankCountMap) {
        long sum = 0L;
        for (Rank r : Rank.values()) {
            int count = rankCountMap.get(r);
            sum += (long) count * r.getPrize();
        }
        return sum;
    }

    public double calculateYieldPercent(long totalPrize, PurchaseAmount amount) {
        int paid = amount.getAmount();
        if (paid == 0) {
            return 0.0;
        }
        double ratio = ((double) totalPrize / paid) * 100.0;
        // 소수점 둘째 자리에서 반올림 -> 소수점 첫째 자리까지
        return Math.round(ratio * 10.0) / 10.0;
    }
}
